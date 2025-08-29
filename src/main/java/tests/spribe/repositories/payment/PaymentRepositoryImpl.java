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
import tests.spribe.dto.payment.PaymentRequest;

import java.math.BigDecimal;
import java.util.Date;

@Repository
@AllArgsConstructor
@Slf4j
public class PaymentRepositoryImpl implements PaymentRepository {

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParamTemplate;
    private final PlatformTransactionManager transactionManager;

    @Override
    public void addPayment(PaymentRequest paymentRequest, BigDecimal amount) {
        final TransactionDefinition transactionDefinition = new DefaultTransactionDefinition();
        final TransactionStatus transactionStatus = transactionManager.getTransaction(transactionDefinition);
        try {
            final Date added = new Date();
            final MapSqlParameterSource params = createAddBookingParams(addBookingRequest, added);
            final String sql = "INSERT INTO payments(id, username, payment_date, amount) VALUES (:id, :userName, NOW(), :started, :amount)";
            namedParamTemplate.update(sql, new MapSqlParameterSource()
                    .addValue("id", paymentRequest.getBookingId())
                    .addValue("username", paymentRequest.getUsername())
                    .addValue("amount", amount));
            transactionManager.commit(transactionStatus);
        } catch (Exception ex) {
            log.error("Error adding payment", ex);
            transactionManager.rollback(transactionStatus);
            throw ex;
        }

    }
}
