package tests.spribe.services.booking;

import java.util.Optional;

public interface BookingService {
    Optional<AddBookingResponse> addBooking(AddBookingRequest addBookingRequest);
    void deleteBooking(Long id);
}
