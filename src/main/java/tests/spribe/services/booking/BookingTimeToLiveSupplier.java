package tests.spribe.services.booking;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.support.CronExpression;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.function.Supplier;

@Service
@RequiredArgsConstructor
public class BookingTimeToLiveSupplier implements Supplier<Long> {

    @Value("${app.obsolete-booking-remove-schedule}")
    private String cronSchedule;

    public Long get() {
        final CronExpression cronExpression = CronExpression.parse(cronSchedule);
        final LocalDateTime now = LocalDateTime.now();
        final LocalDateTime next = cronExpression.next(now);
        final LocalDateTime secondNext = cronExpression.next(next);
        return Duration.between(next, secondNext).toMinutes();
    }
}
