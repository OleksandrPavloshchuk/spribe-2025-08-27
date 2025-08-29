package tests.spribe.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tests.spribe.dto.payment.AddPaymentRequest;
import tests.spribe.dto.payment.GetPaymentResponse;
import tests.spribe.services.payment.PaymentService;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<Void> pay(@RequestBody AddPaymentRequest paymentRequest) {
        paymentService.pay(paymentRequest);
        final URI paymentURI = URI.create("/payment/" + paymentRequest.getBookingId());
        return ResponseEntity.created(paymentURI).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetPaymentResponse> getPayment(@PathVariable Long id) {
        return paymentService.getPayment(id)
                .map(this::getPaymentOK)
                .orElseGet(this::getPaymentNotFound);
    }

    private ResponseEntity<GetPaymentResponse> getPaymentOK(GetPaymentResponse getPaymentResponse) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(getPaymentResponse);
    }

    private ResponseEntity<GetPaymentResponse> getPaymentNotFound() {
        return ResponseEntity
                .notFound()
                .build();
    }
}
