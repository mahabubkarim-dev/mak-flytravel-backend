package com.mak_travel.controller;

import java.sql.Connection;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.sql.DataSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    private final DataSource dataSource;

    public HealthController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping("/health")
    public ResponseEntity> health() {
        Map<String, String> body = new LinkedHashMap<>();
        try (Connection connection = dataSource.getConnection()) {
            if (connection.isValid(3)) {
                body.put("status", "UP");
                body.put("database", "CONNECTED");
                return ResponseEntity.ok(body);
            }
            body.put("status", "DOWN");
            body.put("database", "INVALID");
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(body);
        } catch (Exception ex) {
            body.put("status", "DOWN");
            body.put("database", "ERROR");
            body.put("message", ex.getMessage() != null ? ex.getMessage() : "Database error");
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(body);
        }
    }
}
