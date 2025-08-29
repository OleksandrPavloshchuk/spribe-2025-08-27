package tests.spribe.repositories.payment;

import tests.spribe.dto.booking.GetBookingResponse;
import tests.spribe.dto.payment.AddPaymentRequest;
import tests.spribe.dto.payment.GetPaymentResponse;

import java.math.BigDecimal;
import java.util.Optional;

public interface PaymentRepository {
    // TODO return AddPaymentResponse like AddBookingResponse
    void addPayment(AddPaymentRequest paymentRequest, BigDecimal amount);
    Optional<GetPaymentResponse> getPayment(Long id);
}
