package tests.spribe.services.payment;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tests.spribe.dto.payment.AddPaymentRequest;
import tests.spribe.dto.payment.ExportPaymentRequest;
import tests.spribe.dto.payment.GetPaymentResponse;
import tests.spribe.repositories.payment.PaymentRepository;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository paymentRepository;
    private final AmountCalculator amountCalculator;
    private final PaymentExporter paymentExporter;

    /**
     * TODO add payment status in production system.
     * It should be changed from PENDING by pushes from external payment system to OK or ERROR
     */
    @Override
    public void pay(AddPaymentRequest addPaymentRequest) {
        final BigDecimal amount = amountCalculator.calculateAmount(addPaymentRequest);
        paymentRepository.addPayment(addPaymentRequest, amount);
        // Payment ID coincides with booking ID here:
        paymentRepository.getPayment(addPaymentRequest.getBookingId())
                .map(this::getExportPaymentRequest)
                // TODO create error processing here
                .ifPresent(paymentExporter::export);
    }

    @Override
    public Optional<GetPaymentResponse> getPayment(Long id) {
        return paymentRepository.getPayment(id);
    }

    /**
     * Using classes with the same set of fields may be treated as redundant,
     * but I use it for flexibility.
     */
    private ExportPaymentRequest getExportPaymentRequest(
            GetPaymentResponse getPaymentResponse) {
        final ExportPaymentRequest result = new ExportPaymentRequest();
        result.setPaymentDate(getPaymentResponse.getPaymentDate());
        result.setAmount(getPaymentResponse.getAmount());
        result.setUserName(getPaymentResponse.getUserName());
        result.setId(getPaymentResponse.getId());
        return result;
    }

}
