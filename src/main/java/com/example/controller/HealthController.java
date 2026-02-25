package com.example.controller;

import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthController {

    /**
     * Live endpoint - returns 200 if the application is running
     */
    @GetMapping("/live")
    public ResponseEntity<Map<String, Object>> live() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Application is alive and running");
        response.put("timestamp", LocalDateTime.now());
        response.put("service", "Demo Spring Boot Service");

        return ResponseEntity.ok(response);
    }

    /**
     * Dead endpoint - intentionally returns 503 Service Unavailable
     */
    @GetMapping("/dead")
    public ResponseEntity<Map<String, Object>> dead() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "DOWN");
        response.put("message", "Service is currently unavailable");
        response.put("timestamp", LocalDateTime.now());
        response.put("error_code", "SERVICE_UNAVAILABLE");

        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(response);
    }

}

