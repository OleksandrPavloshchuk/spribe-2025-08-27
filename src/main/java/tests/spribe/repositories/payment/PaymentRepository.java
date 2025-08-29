package tests.spribe.repositories.payment;

import tests.spribe.dto.payment.AddPaymentRequest;

import java.math.BigDecimal;

public interface PaymentRepository {
    void addPayment(AddPaymentRequest paymentRequest, BigDecimal amount);
}
