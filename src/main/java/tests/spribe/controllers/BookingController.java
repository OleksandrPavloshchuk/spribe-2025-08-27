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

/*
package com.example.demo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbc;

    public UserRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<String> findAllNames() {
        return jdbc.query(
                "SELECT name FROM users",
                (rs, rowNum) -> rs.getString("name")
        );
    }

    public void insertUser(String name) {
        jdbc.update("INSERT INTO users(name) VALUES (?)", name);
    }
}


NamedParameterJdbcTemplate namedTemplate = new NamedParameterJdbcTemplate(jdbcTemplate);

List<Long> ids = List.of(1L, 2L, 3L);

String sql = "SELECT * FROM users WHERE id IN (:ids)";

List<User> users = namedTemplate.query(
    sql,
    Map.of("ids", ids),
    new BeanPropertyRowMapper<>(User.class)
);

spring:
  jackson:
    date-format: yyyy-MM-dd HH:mm:ss
    time-zone: UTC

 */
