package tests.spribe.services.booking;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tests.spribe.dto.booking.AddBookingRequest;
import tests.spribe.dto.booking.AddBookingResponse;
import tests.spribe.dto.booking.GetBookingResponse;
import tests.spribe.repositories.booking.BookingRepository;

import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    @Override
    public Optional<AddBookingResponse> addBooking(AddBookingRequest addBookingRequest) {
        return bookingRepository.isUnitAvailable(addBookingRequest)
                ? Optional.of(bookingRepository.addBooking(addBookingRequest))
                : Optional.empty();
    }

    @Override
    public Optional<GetBookingResponse> getBooking(Long id) {
        return bookingRepository.getBooking(id);
    }

    @Override
    public void deleteBooking(Long id) {
        bookingRepository.deleteBooking(id);
    }

}
