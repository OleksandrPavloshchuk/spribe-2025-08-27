package tests.spribe.repositories.payment;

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
import tests.spribe.dto.payment.AddPaymentRequest;
import tests.spribe.dto.payment.GetPaymentResponse;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.Map;
import java.util.Optional;

@Repository
@AllArgsConstructor
@Slf4j
public class PaymentRepositoryImpl implements PaymentRepository {

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParamTemplate;
    private final PlatformTransactionManager transactionManager;

    @Override
    public void addPayment(AddPaymentRequest paymentRequest, BigDecimal amount) {
        final TransactionDefinition transactionDefinition = new DefaultTransactionDefinition();
        final TransactionStatus transactionStatus = transactionManager.getTransaction(transactionDefinition);
        try {
            final Date added = new Date();
            final String sql = "INSERT INTO payments(id, username, payment_date, amount) VALUES (:id, :username, NOW(), :amount)";
            namedParamTemplate.update(sql, new MapSqlParameterSource()
                    .addValue("id", paymentRequest.getBookingId())
                    .addValue("username", paymentRequest.getUserName())
                    .addValue("amount", amount));
            transactionManager.commit(transactionStatus);
        } catch (Exception ex) {
            log.error("Error adding payment", ex);
            transactionManager.rollback(transactionStatus);
            throw ex;
        }

    }

    @Override
    public Optional<GetPaymentResponse> getPayment(Long id) {
        final String sql = "SELECT id, username, payment_date, amount FROM payments WHERE id = :id";
        return namedParamTemplate.query(sql,
                Map.of("id", id),
                (resultSet, rowNum) -> createGetPaymentResponse(resultSet)
        ).stream().findAny();
    }

    private GetPaymentResponse createGetPaymentResponse(ResultSet rs) {
        try {
            final GetPaymentResponse response = new GetPaymentResponse();
            response.setId(rs.getLong("id"));
            response.setUserName(rs.getString("username"));
            response.setPaymentDate(rs.getTimestamp("payment_date"));
            response.setAmount(rs.getBigDecimal("amount"));
            return response;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
