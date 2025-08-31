package tests.spribe.services.booking;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tests.spribe.repositories.booking.BookingRepository;

@Service
@Slf4j
@RequiredArgsConstructor
public class ObsoleteBookingRemover {
    private final BookingRepository bookingRepository;
    private final BookingTimeToLiveProvider bookingTimeToLiveProvider;

    @Scheduled(cron = "${app.obsolete-booking-remove-schedule}")
    public void schedule() {
        removeBookings();
    }

    public void removeBookings() {
        bookingRepository.deleteObsoleteBookings(bookingTimeToLiveProvider.extractMinutesFromCronSchedule());
        log.info("Obsolete bookings have been deleted");
    }

}
