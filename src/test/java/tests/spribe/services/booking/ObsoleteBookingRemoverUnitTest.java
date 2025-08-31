package tests.spribe.services.booking;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import tests.spribe.repositories.booking.BookingRepository;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
@SpringBootTest(properties = {
        "app.obsolete-booking-remove-schedule=0 */5 * * * *"
})
public class ObsoleteBookingRemoverUnitTest {

    @MockBean
    private BookingRepository bookingRepository;

    @Autowired
    private ObsoleteBookingRemover obsoleteBookingRemover;

    @Test
    public void test5minutes() {
        obsoleteBookingRemover.removeBookings();
        final ArgumentCaptor<Long> captor = ArgumentCaptor.forClass(Long.class);
        verify(bookingRepository).deleteObsoleteBookings(captor.capture());
        Assertions.assertEquals(5L, captor.getValue().longValue());
    }
}
