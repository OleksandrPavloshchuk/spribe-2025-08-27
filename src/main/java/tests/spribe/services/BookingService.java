package tests.spribe.services;

import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

public interface BookingService {
    AddUnitResponse addUnit(@RequestBody AddUnitRequest addUnitRequest);
    SelectUnitsResponse selectUnits(SelectUnitsRequest selectUnitsRequest);
    Optional<AddBookingResponse> addBooking(AddBookingRequest addBookingRequest);
    void deleteBooking(Long id);
}
