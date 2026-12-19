package com.covenantClassroom.backend.controllers;

import org.springframework.web.bind.annotation.*;

import com.covenantClassroom.backend.services.TestService;

import java.util.Map;

@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins = "http://localhost:5173")
public class TestController {

    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping
    public Map<String, Object> testConnection() {
        return Map.of(
            "message", testService.getTestMessage(),
            "timestamp", testService.getCurrentTime(),
            "success", true
        );
    }
}
