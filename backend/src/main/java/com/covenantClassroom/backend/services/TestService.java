package com.covenantClassroom.backend.services;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class TestService {

    public String getTestMessage() {
        return "Successfully connected to Spring Boot!";
    }

    public LocalDateTime getCurrentTime() {
        return LocalDateTime.now();
    }
}
