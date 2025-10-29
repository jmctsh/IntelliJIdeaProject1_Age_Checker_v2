package com.example.agechecker.controller;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ShutdownController {

    private final ConfigurableApplicationContext context;

    public ShutdownController(ConfigurableApplicationContext context) {
        this.context = context;
    }

    @PostMapping("/api/shutdown")
    public ResponseEntity<Map<String, String>> shutdown() {
        new Thread(() -> {
            try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            int code = SpringApplication.exit(context, () -> 0);
            System.exit(code);
        }).start();
        return ResponseEntity.ok(Map.of("status", "shutting_down"));
    }
}