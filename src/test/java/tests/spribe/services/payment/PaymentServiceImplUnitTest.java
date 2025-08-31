package tests.spribe.services.payment;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import tests.spribe.dto.payment.AddPaymentRequest;
import tests.spribe.dto.payment.ExportPaymentRequest;
import tests.spribe.dto.payment.GetPaymentResponse;
import tests.spribe.repositories.payment.PaymentRepository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceImplUnitTest {

    @Mock
    private PaymentRepository paymentRepository;
    @Mock
    private AmountCalculator amountCalculator;
    @Mock
    private PaymentExporter paymentExporter;

    @InjectMocks
    private PaymentServiceImpl paymentService;

    @Test
    public void payOK() {
        doReturn(BigDecimal.valueOf(30L)).when(amountCalculator).calculateAmount(any());
        final GetPaymentResponse getPaymentResponse = new GetPaymentResponse();
        getPaymentResponse.setAmount(BigDecimal.valueOf(300L));
        getPaymentResponse.setPaymentDate(Date.from(Instant.parse("2025-11-20T00:00:00Z")));
        getPaymentResponse.setId(1024L);
        getPaymentResponse.setUserName("user");
        doReturn(Optional.of(getPaymentResponse)).when(paymentRepository).getPayment(1L);
        final AddPaymentRequest addPaymentRequest = new AddPaymentRequest();
        addPaymentRequest.setUserName("user");
        addPaymentRequest.setBookingId(1L);
        paymentService.pay(addPaymentRequest);
        final ArgumentCaptor<AddPaymentRequest> addPaymentRequestCaptor =
                ArgumentCaptor.forClass(AddPaymentRequest.class);
        final ArgumentCaptor<BigDecimal> paymentAmountCaptor = ArgumentCaptor.forClass(BigDecimal.class);
        verify(paymentRepository).addPayment(addPaymentRequestCaptor.capture(),  paymentAmountCaptor.capture());
        Assertions.assertEquals(BigDecimal.valueOf(30L), paymentAmountCaptor.getValue());
        Assertions.assertEquals(addPaymentRequest, addPaymentRequestCaptor.getValue());
        final ArgumentCaptor<ExportPaymentRequest> exportPaymentRequestArgumentCaptor =
                ArgumentCaptor.forClass(ExportPaymentRequest.class);
        verify(paymentExporter).export(exportPaymentRequestArgumentCaptor.capture());
        final ExportPaymentRequest exportPaymentRequest = exportPaymentRequestArgumentCaptor.getValue();
        Assertions.assertNotNull(exportPaymentRequest);
        Assertions.assertEquals(getPaymentResponse.getPaymentDate(), exportPaymentRequest.getPaymentDate());
        Assertions.assertEquals(getPaymentResponse.getId(), exportPaymentRequest.getId());
        Assertions.assertEquals(getPaymentResponse.getAmount(), exportPaymentRequest.getAmount());
        Assertions.assertEquals(getPaymentResponse.getUserName(), exportPaymentRequest.getUserName());
    }

    @Test
    public void payFailed() {
        doReturn(BigDecimal.valueOf(100L)).when(amountCalculator).calculateAmount(any());
        doReturn(Optional.empty()).when(paymentRepository).getPayment(3L);
        final AddPaymentRequest addPaymentRequest = new AddPaymentRequest();
        addPaymentRequest.setUserName("other user");
        addPaymentRequest.setBookingId(3L);
        paymentService.pay(addPaymentRequest);
        final ArgumentCaptor<AddPaymentRequest> addPaymentRequestCaptor =
                ArgumentCaptor.forClass(AddPaymentRequest.class);
        verify(paymentExporter, never()).export(any());
    }

    @Test
    public void getPaymentOK() {
        final GetPaymentResponse getPaymentResponse = new GetPaymentResponse();
        getPaymentResponse.setAmount(BigDecimal.valueOf(1300L));
        getPaymentResponse.setPaymentDate(Date.from(Instant.parse("2025-12-01T00:00:00Z")));
        getPaymentResponse.setId(-6L);
        getPaymentResponse.setUserName("user 1");
        doReturn(Optional.of(getPaymentResponse)).when(paymentRepository).getPayment(11L);
        final Optional<GetPaymentResponse> expectedOpt = paymentService.getPayment(11L);
        Assertions.assertTrue(expectedOpt.isPresent());
        Assertions.assertEquals(getPaymentResponse, expectedOpt.get());
    }

}
