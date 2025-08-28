package tests.spribe.services.booking;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParamTemplate;
    private final PlatformTransactionManager transactionManager;

    @Override
    public Optional<AddBookingResponse> addBooking(AddBookingRequest addBookingRequest) {
        return isUnitAvailable(addBookingRequest)
                ? Optional.of(doAddBooking(addBookingRequest))
                : Optional.empty();
    }

    @Override
    public Optional<GetBookingResponse> getBooking(Long id) {
        final String sql = "SELECT id, username, unitname, started, ended, added FROM bookings WHERE id = :id";
        return namedParamTemplate.query(sql,
                Map.of("id", id),
                (resultSet, rowNum) -> createGetBookingResponse(resultSet)
        ).stream().findAny();
    }

    @Override
    public void deleteBooking(Long id) {
        // TODO
    }

    private boolean isUnitAvailable(AddBookingRequest addBookingRequest) {
        final String sql = "SELECT count(1) FROM bookings WHERE unitname = :unitName AND started < :newEnd AND ended > :newStart";
        final Integer exists = namedParamTemplate.queryForObject(sql,
                Map.of(
                        "unitName", addBookingRequest.getUnitName(),
                        "newStart", addBookingRequest.getStarted(),
                        "newEnd", addBookingRequest.getEnded()
                ), Integer.class
        );
        return exists == 0;
    }

    private AddBookingResponse doAddBooking(AddBookingRequest addBookingRequest) {
        final TransactionDefinition transactionDefinition = new DefaultTransactionDefinition();
        final TransactionStatus transactionStatus = transactionManager.getTransaction(transactionDefinition);
        try {
            final Date added = new Date();
            final MapSqlParameterSource params = createAddBookingParams(addBookingRequest, added);
            final String sql = "INSERT INTO bookings(username, unitname, added, started, ended) VALUES (:userName, :unitName, :added, :started, :ended) RETURNING id";
            final NamedParameterJdbcTemplate namedParamTemplate = new NamedParameterJdbcTemplate(jdbcTemplate);
            final Long id = namedParamTemplate.queryForObject(sql, params, Long.class);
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
            response.setUserName(rs.getString("user_name"));
            response.setUnitName(rs.getString("unit_name"));
            response.setAdded(rs.getTimestamp("added"));
            response.setStarted(rs.getTimestamp("started"));
            response.setEnded(rs.getTimestamp("ended"));
            return response;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
