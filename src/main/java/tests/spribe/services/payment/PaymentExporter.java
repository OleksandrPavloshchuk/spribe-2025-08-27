package tests.spribe.services.payment;

import tests.spribe.dto.payment.ExportPaymentRequest;

public interface PaymentExporter {
    void export(ExportPaymentRequest exportPaymentRequest);
}
