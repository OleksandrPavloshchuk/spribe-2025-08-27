package tests.spribe.services.booking;

import tests.spribe.dto.booking.AddBookingRequest;
import tests.spribe.dto.booking.AddBookingResponse;
import tests.spribe.dto.booking.GetBookingResponse;

import java.util.Optional;

public interface BookingService {
    Optional<AddBookingResponse> addBooking(AddBookingRequest addBookingRequest);
    Optional<GetBookingResponse> getBooking(Long id);
    void deleteBooking(Long id);
}
