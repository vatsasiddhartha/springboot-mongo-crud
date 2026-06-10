package com.example.crudapi.controller;

import com.example.crudapi.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Simple health-check endpoint used to verify the application is running.
 */
@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public ResponseEntity<ApiResponse<Map<String, String>>> health() {
        Map<String, String> info = Map.of(
                "status", "UP",
                "app", "Spring Boot MongoDB CRUD API",
                "version", "1.0.0"
        );
        return ResponseEntity.ok(ApiResponse.success("Application is running", info));
    }
}
