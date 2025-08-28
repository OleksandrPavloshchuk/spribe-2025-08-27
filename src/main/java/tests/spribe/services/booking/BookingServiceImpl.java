package tests.spribe.services.booking;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class BookingServiceImpl implements BookingService {

    @Override
    public Optional<AddBookingResponse> addBooking(AddBookingRequest addBookingRequest) {
        // TODO
        return Optional.of(new AddBookingResponse());
    }

    @Override
    public Optional<GetBookingResponse> getBooking(Long id) {
        // TODO
        return Optional.empty();
    }

    @Override
    public void deleteBooking(Long id) {
        // TODO
    }

}
