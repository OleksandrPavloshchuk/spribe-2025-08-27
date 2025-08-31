package tests.spribe.services.payment;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import tests.spribe.dto.booking.GetBookingResponse;
import tests.spribe.dto.payment.AddPaymentRequest;
import tests.spribe.repositories.booking.BookingRepository;
import tests.spribe.repositories.unit.UnitRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class AmountCalculator {

    private final UnitRepository unitRepository;
    private final BookingRepository bookingRepository;

    @Value("${app.toll-percent:15}")
    private Integer tollPercent;

    public BigDecimal calculateAmount(AddPaymentRequest paymentRequest) {
        return bookingRepository.getBooking(paymentRequest.getBookingId())
                .map( this::calculateAmount)
                .orElseThrow( () -> new IllegalArgumentException("Unexpected booking id " + paymentRequest.getBookingId()));
    }

    private BigDecimal calculateAmount(GetBookingResponse resp) {
        final long diffInMillis = resp.getEnded().getTime() - resp.getStarted().getTime();
        final BigDecimal diffInDays = BigDecimal.valueOf(TimeUnit.MILLISECONDS.toDays(diffInMillis));
        final BigDecimal price = unitRepository.getUnitPrice(resp.getUnitName());
        return price
                .multiply(diffInDays)
                .multiply(BigDecimal.valueOf(100 + tollPercent))
                .divide(BigDecimal.valueOf(100), RoundingMode.CEILING);
    }
}
