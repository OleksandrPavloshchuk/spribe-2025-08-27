package tests.spribe.services.booking;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.support.CronExpression;
import org.springframework.stereotype.Service;
import tests.spribe.repositories.booking.BookingRepository;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class ObsoleteBookingRemover {
    private final BookingRepository bookingRepository;

    @Value("${app.obsolete-booking-remove-schedule}")
    private String cronSchedule;

    @Scheduled(cron = "${app.obsolete-booking-remove-schedule}")
    public void schedule() {
        removeBookings();
    }

    public void removeBookings() {
        bookingRepository.deleteObsoleteBookings(extractMinutesFromCronSchedule());
        log.info("Obsolete bookings have been deleted");
    }

    private long extractMinutesFromCronSchedule() {
        final CronExpression cronExpression = CronExpression.parse(cronSchedule);
        final LocalDateTime now = LocalDateTime.now();
        final LocalDateTime next = cronExpression.next(now);
        final LocalDateTime secondNext = cronExpression.next(next);
        return Duration.between(next, secondNext).toMinutes();
    }
}
