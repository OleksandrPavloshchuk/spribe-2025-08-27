package tests.spribe.repositories.booking;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import tests.spribe.dto.booking.AddBookingRequest;
import tests.spribe.dto.booking.AddBookingResponse;
import tests.spribe.dto.booking.GetBookingResponse;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Repository
@AllArgsConstructor
public class BookingRepositoryImpl implements BookingRepository {

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private final PlatformTransactionManager transactionManager;

    @Override
    public Optional<GetBookingResponse> getBooking(Long id) {
        final String sql = "SELECT id, username, unitname, started, ended, added FROM bookings WHERE id = :id";
        return namedParameterJdbcTemplate.query(sql,
                Map.of("id", id),
                (resultSet, rowNum) -> createGetBookingResponse(resultSet)
        ).stream().findAny();
    }

    @Override
    public void deleteBooking(Long id) {
        final TransactionDefinition transactionDefinition = new DefaultTransactionDefinition();
        final TransactionStatus transactionStatus = transactionManager.getTransaction(transactionDefinition);
        try {
            jdbcTemplate.update("DELETE FROM bookings WHERE id=?", id);
            transactionManager.commit(transactionStatus);
        } catch (Exception ex) {
            log.error("Error deletion of booking", ex);
            transactionManager.rollback(transactionStatus);
            throw ex;
        }
    }

    @Override
    public void deleteObsoleteBookings(long minutes) {
        final TransactionDefinition transactionDefinition = new DefaultTransactionDefinition();
        final TransactionStatus transactionStatus = transactionManager.getTransaction(transactionDefinition);
        try {
            final MapSqlParameterSource params = new MapSqlParameterSource()
                    .addValue("minutes", minutes);
            final String sql = " DELETE FROM bookings b "
                + " WHERE added < now() - (:minutes * interval '1 minute') "
                    + " AND NOT EXISTS (SELECT 1 FROM payments p WHERE b.id=p.id) ";
            namedParameterJdbcTemplate.update(sql, params);
            transactionManager.commit(transactionStatus);
        } catch (Exception ex) {
            log.error("Error deletion of obsolete bookings", ex);
            transactionManager.rollback(transactionStatus);
            throw ex;
        }
    }

    @Override
    public boolean isUnitAvailable(AddBookingRequest addBookingRequest) {
        final String sql = "SELECT count(1) FROM bookings WHERE unitname = :unitName AND started < :newEnd AND ended > :newStart";
        final Integer exists = namedParameterJdbcTemplate.queryForObject(sql,
                Map.of(
                        "unitName", addBookingRequest.getUnitName(),
                        "newStart", addBookingRequest.getStarted(),
                        "newEnd", addBookingRequest.getEnded()
                ), Integer.class
        );
        return exists == 0;
    }

    @Override
    public AddBookingResponse addBooking(AddBookingRequest addBookingRequest) {
        final TransactionDefinition transactionDefinition = new DefaultTransactionDefinition();
        final TransactionStatus transactionStatus = transactionManager.getTransaction(transactionDefinition);
        try {
            final Date added = new Date();
            final MapSqlParameterSource params = createAddBookingParams(addBookingRequest, added);
            final String sql = "INSERT INTO bookings(username, unitname, added, started, ended) VALUES (:userName, :unitName, :added, :started, :ended) RETURNING id";
            final Long id = namedParameterJdbcTemplate.queryForObject(sql, params, Long.class);
            transactionManager.commit(transactionStatus);
            return createAddBookingResponse(addBookingRequest, id, added);
        } catch (Exception ex) {
            log.error("Error adding booking", ex);
            transactionManager.rollback(transactionStatus);
            throw ex;
        }
    }

    private MapSqlParameterSource createAddBookingParams(AddBookingRequest addBookingRequest, Date added) {
        return new MapSqlParameterSource()
                .addValue("userName", addBookingRequest.getUserName())
                .addValue("unitName", addBookingRequest.getUnitName())
                .addValue("started", addBookingRequest.getStarted())
                .addValue("ended", addBookingRequest.getEnded())
                .addValue("added", added);
    }

    private AddBookingResponse createAddBookingResponse(AddBookingRequest req, Long id, Date added) {
        final AddBookingResponse response = new AddBookingResponse();
        response.setId(id);
        response.setUserName(req.getUserName());
        response.setUnitName(req.getUnitName());
        response.setAdded(added);
        response.setStarted(req.getStarted());
        response.setEnded(req.getEnded());
        return response;
    }

    private GetBookingResponse createGetBookingResponse(ResultSet rs) {
        try {
            final GetBookingResponse response = new GetBookingResponse();
            response.setId(rs.getLong("id"));
            response.setUserName(rs.getString("username"));
            response.setUnitName(rs.getString("unitname"));
            response.setAdded(rs.getTimestamp("added"));
            response.setStarted(rs.getTimestamp("started"));
            response.setEnded(rs.getTimestamp("ended"));
            return response;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
