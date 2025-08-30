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
import tests.spribe.dto.payment.AddPaymentRequest;
import tests.spribe.dto.payment.GetPaymentResponse;
import tests.spribe.services.payment.PaymentService;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@RequestMapping("/payment")
@Tag(name = "Payments", description = "Creating of payments from bookings")
public class PaymentController {

    private final PaymentService paymentService;

    @Operation(summary = "Create payment for request and send it to external system.")
    @ApiResponse(responseCode = "201", description = "Payment was created and send successfully.")
    @PostMapping
    public ResponseEntity<Void> pay(@RequestBody AddPaymentRequest paymentRequest) {
        paymentService.pay(paymentRequest);
        final URI paymentURI = URI.create("/payment/" + paymentRequest.getBookingId());
        return ResponseEntity.created(paymentURI).build();
    }

    @Operation(summary = "Get payment by ID (which coincides with booking ID).")
    @ApiResponse(responseCode = "200", description = "Payment is found.")
    @ApiResponse(responseCode = "404", description = "Payment is not found.")
    @GetMapping("/{id}")
    public ResponseEntity<GetPaymentResponse> getPayment(@PathVariable Long id) {
        return paymentService.getPayment(id)
                .map(this::getPaymentOK)
                .orElseGet(this::getPaymentNotFound);
    }

    private ResponseEntity<GetPaymentResponse> getPaymentOK(GetPaymentResponse getPaymentResponse) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .body(getPaymentResponse);
    }

    private ResponseEntity<GetPaymentResponse> getPaymentNotFound() {
        return ResponseEntity
                .notFound()
                .build();
    }
}
