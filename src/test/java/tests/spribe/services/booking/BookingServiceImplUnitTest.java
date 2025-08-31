package tests.spribe.services.booking;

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
import org.springframework.context.annotation.Bean;
import tests.spribe.dto.booking.AddBookingRequest;
import tests.spribe.dto.booking.AddBookingResponse;
import tests.spribe.dto.booking.GetBookingResponse;
import tests.spribe.repositories.booking.BookingRepository;

import java.time.Instant;
import java.util.Date;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookingServiceImplUnitTest {

    @Mock
    private BookingRepository bookingRepository;

    @InjectMocks
    private BookingServiceImpl bookingService;

    @Test
    public void addBookingOK() {
        final AddBookingRequest addBookingRequest = new AddBookingRequest();
        addBookingRequest.setStarted(Date.from(Instant.parse("2025-08-31T12:00:00Z")));
        addBookingRequest.setEnded(Date.from(Instant.parse("2025-09-30T12:00:00Z")));
        addBookingRequest.setUnitName("unit");
        addBookingRequest.setUserName("user");

        final AddBookingResponse addBookingResponse = new AddBookingResponse();
        addBookingResponse.setId(-3L);
        addBookingResponse.setUnitName("unit-response");
        addBookingResponse.setUserName("user-response");
        addBookingResponse.setStarted(Date.from(Instant.parse("2025-08-31T12:00:00Z")));
        addBookingResponse.setEnded(Date.from(Instant.parse("2025-09-30T12:00:00Z")));
        doReturn(addBookingResponse).when(bookingRepository).addBooking(any());
        doReturn(true).when(bookingRepository).isUnitAvailable(any(AddBookingRequest.class));
        final Optional<AddBookingResponse> actualOpt = bookingService.addBooking(addBookingRequest);
        Assertions.assertTrue(actualOpt.isPresent());
        Assertions.assertEquals(addBookingResponse, actualOpt.get());
        final ArgumentCaptor<AddBookingRequest> captor = ArgumentCaptor.forClass(AddBookingRequest.class);
        verify(bookingRepository).addBooking(captor.capture());
        Assertions.assertEquals(addBookingRequest, captor.getValue());
    }

    @Test
    public void addBookingConflict() {
        final AddBookingRequest addBookingRequest = new AddBookingRequest();
        addBookingRequest.setStarted(Date.from(Instant.parse("2025-09-02T12:00:00Z")));
        addBookingRequest.setEnded(Date.from(Instant.parse("2025-09-10T12:00:00Z")));
        addBookingRequest.setUnitName("unit");
        addBookingRequest.setUserName("user");

        doReturn(false).when(bookingRepository).isUnitAvailable(any(AddBookingRequest.class));
        final Optional<AddBookingResponse> actualOpt = bookingService.addBooking(addBookingRequest);
        Assertions.assertFalse(actualOpt.isPresent());
        verify(bookingRepository, never()).addBooking(any());
    }

    @Test
    public void getBookingOK() {
        final GetBookingResponse getBookingResponse = new GetBookingResponse();
        getBookingResponse.setId(-3L);
        getBookingResponse.setUnitName("unit-response");
        getBookingResponse.setUserName("user-response");
        getBookingResponse.setStarted(Date.from(Instant.parse("2025-08-31T12:00:00Z")));
        getBookingResponse.setEnded(Date.from(Instant.parse("2025-09-30T12:00:00Z")));
        doReturn(Optional.of(getBookingResponse)).when(bookingRepository).getBooking(any());
        final Optional<GetBookingResponse> actualOpt = bookingService.getBooking(-1L);
        Assertions.assertTrue(actualOpt.isPresent());
        final GetBookingResponse actual = actualOpt.get();
        Assertions.assertEquals(getBookingResponse.getUnitName(), actual.getUnitName());
        Assertions.assertEquals(getBookingResponse.getUserName(), actual.getUserName());
        Assertions.assertEquals(getBookingResponse.getStarted(), actual.getStarted());
        Assertions.assertEquals(getBookingResponse.getEnded(), actual.getEnded());
    }

    @Test
    public void getBookingNotFound() {
        doReturn(Optional.empty()).when(bookingRepository).getBooking(any());
        final Optional<GetBookingResponse> actualOpt = bookingService.getBooking(-13L);
        Assertions.assertFalse(actualOpt.isPresent());
    }

    @Test
    public void deleteBooking() {
        bookingService.deleteBooking(-42L);
        final ArgumentCaptor<Long> captor = ArgumentCaptor.forClass(Long.class);
        verify(bookingRepository).deleteBooking(captor.capture());
        Assertions.assertEquals(-42L, captor.getValue());
    }
}
