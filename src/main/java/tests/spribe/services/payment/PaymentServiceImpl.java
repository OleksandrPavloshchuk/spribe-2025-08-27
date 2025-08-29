package tests.spribe.services.payment;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tests.spribe.dto.payment.AddPaymentRequest;
import tests.spribe.dto.payment.GetPaymentResponse;
import tests.spribe.repositories.payment.PaymentRepository;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository paymentRepository;
    private final AmountCalculator amountCalculator;

    @Override
    public void pay(AddPaymentRequest paymentRequest) {
        final BigDecimal amount = amountCalculator.calculateAmount(paymentRequest);
        paymentRepository.addPayment(paymentRequest, amount);
        // TODO send payment to external payment system
    }

    @Override
    public Optional<GetPaymentResponse> getPayment(Long id) {
        return paymentRepository.getPayment(id);
    }
}
