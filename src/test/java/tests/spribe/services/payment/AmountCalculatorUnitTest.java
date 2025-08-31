package tests.spribe.services.payment;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import tests.spribe.dto.booking.GetBookingResponse;
import tests.spribe.dto.payment.AddPaymentRequest;
import tests.spribe.repositories.booking.BookingRepository;
import tests.spribe.repositories.unit.UnitRepository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;

@ExtendWith(MockitoExtension.class)
public class AmountCalculatorUnitTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private UnitRepository unitRepository;

    @InjectMocks
    private AmountCalculator amountCalculator;

    @Test
    public void calculateIfBookingExists() {
        ReflectionTestUtils.setField(amountCalculator, "tollPercent", 20);
        final GetBookingResponse getBookingResponse = new GetBookingResponse();
        getBookingResponse.setStarted(Date.from(Instant.parse("2025-10-01T12:00:00Z")));
        getBookingResponse.setEnded(Date.from(Instant.parse("2025-10-14T12:00:00Z")));
        doReturn(Optional.of(getBookingResponse)).when(bookingRepository).getBooking(-6L);
        doReturn(BigDecimal.valueOf(201L)).when(unitRepository).getUnitPrice(any());
        final AddPaymentRequest request = new AddPaymentRequest();
        request.setBookingId(-6L);
        final BigDecimal amount = amountCalculator.calculateAmount(request);
        // amount = price * num_days * (100 + percent) / 100
        Assertions.assertEquals(BigDecimal.valueOf(3136L), amount);
    }

    @Test
    public void throwExceptionIfBookingIsNotFound() {
        doReturn(Optional.empty()).when(bookingRepository).getBooking(19L);
        final AddPaymentRequest request = new AddPaymentRequest();
        request.setBookingId(19L);
        Assertions.assertThrows(IllegalArgumentException.class, () -> amountCalculator.calculateAmount(request));
    }
}
