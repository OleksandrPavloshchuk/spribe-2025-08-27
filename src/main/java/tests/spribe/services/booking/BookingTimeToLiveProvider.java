package tests.spribe.services.booking;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.support.CronExpression;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BookingTimeToLiveProvider {

    @Value("${app.obsolete-booking-remove-schedule}")
    private String cronSchedule;

    public long extractMinutesFromCronSchedule() {
        final CronExpression cronExpression = CronExpression.parse(cronSchedule);
        final LocalDateTime now = LocalDateTime.now();
        final LocalDateTime next = cronExpression.next(now);
        final LocalDateTime secondNext = cronExpression.next(next);
        return Duration.between(next, secondNext).toMinutes();
    }
}
