package tests.spribe.services;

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
    public void deleteBooking(Long id) {
        // TODO
    }

    @Override
    public AddUnitResponse addUnit(AddUnitRequest addUnitRequest) {
        // TODO
        return new AddUnitResponse();
    }

    @Override
    public SelectUnitsResponse selectUnits(SelectUnitsRequest selectUnitsRequest) {
        // TODO
        return new SelectUnitsResponse();
    }
}
