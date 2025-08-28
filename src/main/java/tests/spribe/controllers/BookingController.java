package tests.spribe.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tests.spribe.services.booking.AddBookingRequest;
import tests.spribe.services.booking.AddBookingResponse;
import tests.spribe.services.booking.BookingService;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<Optional<AddBookingResponse>> addBooking(@RequestBody AddBookingRequest addBookingRequest) {
        return ResponseEntity.ok(bookingService.addBooking(addBookingRequest));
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
