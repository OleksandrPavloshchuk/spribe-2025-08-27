package tests.spribe.repositories.payment;

import tests.spribe.dto.payment.PaymentRequest;

import java.math.BigDecimal;

public interface PaymentRepository {
    void addPayment(PaymentRequest paymentRequest, BigDecimal amount);
}
