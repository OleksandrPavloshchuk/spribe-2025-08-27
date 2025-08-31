package tests.spribe.services.booking;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tests.spribe.repositories.booking.BookingRepository;

import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class ObsoleteBookingRemoverUnitTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private BookingTimeToLiveSupplier bookingTimeToLiveSupplier;

    @InjectMocks
    private ObsoleteBookingRemover obsoleteBookingRemover;

    @Test
    public void test5minutes() {
        doReturn(5L).when(bookingTimeToLiveSupplier).get();
        obsoleteBookingRemover.removeBookings();
        final ArgumentCaptor<Long> captor = ArgumentCaptor.forClass(Long.class);
        verify(bookingRepository).deleteObsoleteBookings(captor.capture());
        Assertions.assertEquals(5L, captor.getValue().longValue());
    }
}
