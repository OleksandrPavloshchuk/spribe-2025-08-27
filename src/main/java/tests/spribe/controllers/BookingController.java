package tests.spribe.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/booking")
public class BookingController {

    @GetMapping
    public String hello() {
        return "hello";
    }

    @PostMapping
    public ResponseEntity<AddBookingResponse>  addBooking(@RequestBody AddBookingRequest addBookingRequest) {
        // TODO
        final AddBookingResponse addBookingResponse = new AddBookingResponse();
        return ResponseEntity.ok(addBookingResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelBooking(@PathVariable Long id) {
        // TODO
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
