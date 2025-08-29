package tests.spribe.services.payment;

import tests.spribe.dto.payment.AddPaymentRequest;
import tests.spribe.dto.payment.GetPaymentResponse;

import java.util.Optional;

public interface PaymentService {
    void pay(AddPaymentRequest paymentRequest);
    Optional<GetPaymentResponse> getPayment(Long id);
}
