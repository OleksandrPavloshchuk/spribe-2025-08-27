package tests.spribe.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tests.spribe.services.unit.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/unit")
public class UnitController {

    private final UnitService unitService;

    @PostMapping
    public ResponseEntity<AddUnitResponse> addUnit(@RequestBody AddUnitRequest addUnitRequest) {
        return ResponseEntity.ok(unitService.addUnit(addUnitRequest));
    }

    @PostMapping("/selectFree")
    public ResponseEntity<SelectUnitsResponse> selectFreeUnits(@RequestBody SelectUnitsRequest selectUnitsRequest) {
        return ResponseEntity.ok(unitService.selectUnits(selectUnitsRequest));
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
