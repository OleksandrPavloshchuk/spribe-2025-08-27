package tests.spribe.services.booking;

import java.util.Optional;

public interface BookingService {
    Optional<AddBookingResponse> addBooking(AddBookingRequest addBookingRequest);
    Optional<GetBookingResponse> getBooking(Long id);
    void deleteBooking(Long id);
}
