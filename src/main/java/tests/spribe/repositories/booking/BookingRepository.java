package tests.spribe.repositories.booking;

import tests.spribe.dto.booking.AddBookingRequest;
import tests.spribe.dto.booking.AddBookingResponse;
import tests.spribe.dto.booking.GetBookingResponse;

import java.util.Optional;

public interface BookingRepository {
    AddBookingResponse addBooking(AddBookingRequest addBookingRequest);
    boolean isUnitAvailable(AddBookingRequest addBookingRequest);
    Optional<GetBookingResponse> getBooking(Long id);
    void deleteBooking(Long id);
    void deleteObsoleteBookings(long minutes);
}
