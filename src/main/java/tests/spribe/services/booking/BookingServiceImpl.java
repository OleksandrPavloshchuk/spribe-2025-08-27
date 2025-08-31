package tests.spribe.services.booking;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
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
        Optional<AddBookingResponse> result = Optional.empty();
        if (bookingRepository.isUnitAvailable(addBookingRequest)) {
            final AddBookingResponse response = bookingRepository.addBooking(addBookingRequest);
            cacheBooking(response);
            result = Optional.of(response);
        }
        return result;
    }

    @Override
    @Cacheable(value = "bookings", key = "#id")
    public Optional<GetBookingResponse> getBooking(Long id) {
        return bookingRepository.getBooking(id);
    }

    @Override
    @CacheEvict(value = "bookings", key = "#id")
    public void deleteBooking(Long id) {
        bookingRepository.deleteBooking(id);
    }

    // This method is created only for caching
    @CachePut(value = "bookings", key = "#booking.id")
    public AddBookingResponse cacheBooking(AddBookingResponse booking) {
        return booking;
    }

}
