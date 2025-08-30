package tests.spribe.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tests.spribe.dto.booking.AddBookingRequest;
import tests.spribe.dto.booking.AddBookingResponse;
import tests.spribe.services.booking.BookingService;
import tests.spribe.dto.booking.GetBookingResponse;

import java.net.URI;

@Tag(name = "Booking", description = "Booking of units")
@RestController
@RequiredArgsConstructor
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    @Operation(summary = "Create new booking, if unit is not busy.")
    @ApiResponse(responseCode = "201", description = "Booking is created.")
    @ApiResponse(responseCode = "409", description = "Can't create new booking because it's already busy.")
    @PostMapping
    public ResponseEntity<AddBookingResponse> addBooking(@RequestBody AddBookingRequest addBookingRequest) {
        return bookingService.addBooking(addBookingRequest)
                .map(this::addBookingOK)
                .orElseGet(this::addBookingConflict);
    }

    @Operation(summary = "Retrieve booking by it's Id")
    @ApiResponse(responseCode = "200", description = "Booking is found.")
    @ApiResponse(responseCode = "404", description = "Booking is not found.")
    @GetMapping("/{id}")
    public ResponseEntity<GetBookingResponse> getBooking(@PathVariable Long id) {
        return bookingService.getBooking(id)
                .map(this::getBookingOK)
                .orElseGet(this::getBookingNotFound);
    }

    @Operation(summary = "Delete booking by Id.")
    @ApiResponse(responseCode = "204", description = "Booking is deleted.")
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
                .created(URI.create("/booking/" + addBookingResponse.getId()))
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
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .body(addBookingResponse);
    }

    private ResponseEntity<GetBookingResponse> getBookingNotFound() {
        return ResponseEntity
                .notFound()
                .build();
    }

}
