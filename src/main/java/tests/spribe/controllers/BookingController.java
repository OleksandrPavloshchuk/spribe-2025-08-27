package tests.spribe.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tests.spribe.services.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<AddBookingResponse> addBooking(@RequestBody AddBookingRequest addBookingRequest) {
        final AddBookingResponse result = bookingService.addBooking(addBookingRequest);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/select")
    public ResponseEntity<SelectUnitsResponse> selectUnits(@RequestBody SelectUnitsRequest selectUnitsRequest) {
        final SelectUnitsResponse selectUnitsResponse = bookingService.selectUnits(selectUnitsRequest);
        return ResponseEntity.ok(selectUnitsResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return ResponseEntity.ok().build();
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

 */
