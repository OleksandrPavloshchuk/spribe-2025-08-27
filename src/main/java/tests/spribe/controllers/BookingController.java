package tests.spribe.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tests.spribe.services.booking.AddBookingRequest;
import tests.spribe.services.booking.AddBookingResponse;
import tests.spribe.services.booking.BookingService;
import tests.spribe.services.booking.GetBookingResponse;

@RestController
@RequiredArgsConstructor
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<AddBookingResponse> addBooking(@RequestBody AddBookingRequest addBookingRequest) {
        return bookingService.addBooking(addBookingRequest)
                .map(this::addBookingOK)
                .orElseGet(this::addBookingConflict);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetBookingResponse> getBooking(@PathVariable Long id) {
        return bookingService.getBooking(id)
                .map(this::getBookingOK)
                .orElseGet(this::getBookingNotFound);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .header(HttpHeaders.WARNING, "Booking is deleted")
                .build();
    }

    private ResponseEntity<AddBookingResponse> addBookingOK(AddBookingResponse addBookingResponse) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header(HttpHeaders.LOCATION, "/booking/" + addBookingResponse.getId())
                .body(addBookingResponse);
    }

    private ResponseEntity<AddBookingResponse> addBookingConflict() {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .header(HttpHeaders.WARNING, "Unit is busy")
                .build();
    }

    private ResponseEntity<GetBookingResponse> getBookingOK(GetBookingResponse addBookingResponse) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(addBookingResponse);
    }

    private ResponseEntity<GetBookingResponse> getBookingNotFound() {
        return ResponseEntity
                .notFound()
                .build();
    }

}
