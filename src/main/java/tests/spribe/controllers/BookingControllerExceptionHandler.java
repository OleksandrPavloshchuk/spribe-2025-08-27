package tests.spribe.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tests.spribe.services.AlreadyBookedException;

@RestControllerAdvice
public class BookingControllerExceptionHandler {

    @ExceptionHandler(AlreadyBookedException.class)
    public ResponseEntity<?> handleAlreadyBookedException(AlreadyBookedException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(e.getMessage());
    }
}
