package tests.spribe.services;

public interface BookingService {
    AddBookingResponse addBooking(AddBookingRequest addBookingRequest);
    void deleteBooking(Long id);
    SelectUnitsResponse selectUnits(SelectUnitsRequest selectUnitsRequest);
}
