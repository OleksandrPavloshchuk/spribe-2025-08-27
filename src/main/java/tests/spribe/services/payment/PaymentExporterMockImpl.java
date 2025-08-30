package tests.spribe.services.payment;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tests.spribe.dto.payment.ExportPaymentRequest;

/**
 * Temporary solution for test.
 * It will be substituted by real connector to external system in "production" application.
 */

@Service
@Slf4j
public class PaymentExporterMockImpl implements PaymentExporter {

    @Override
    public void export(ExportPaymentRequest exportPaymentRequest) {
        log.info("Payment exported: id = {}, amount={}, user={}, payment_date={}",
                exportPaymentRequest.getId(),
                exportPaymentRequest.getAmount(),
                exportPaymentRequest.getUserName(),
                exportPaymentRequest.getPaymentDate());
    }
}
