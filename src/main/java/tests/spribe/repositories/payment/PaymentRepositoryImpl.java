package tests.spribe.repositories.payment;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import tests.spribe.dto.payment.PaymentRequest;

import java.math.BigDecimal;

@Repository
@AllArgsConstructor
public class PaymentRepositoryImpl implements PaymentRepository {

    
    @Override
    public void addPayment(PaymentRequest paymentRequest, BigDecimal amount) {

    }
}
