package tests.spribe.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class BookingServiceImpl implements BookingService {
    @Override
    public AddBookingResponse addBooking(AddBookingRequest addBookingRequest) {
        // TODO
        return new AddBookingResponse();
    }

    @Override
    public void deleteBooking(Long id) {
        // TODO
    }

    @Override
    public SelectUnitsResponse selectUnits(SelectUnitsRequest selectUnitsRequest) {
        // TODO
        return new SelectUnitsResponse();
    }
}
