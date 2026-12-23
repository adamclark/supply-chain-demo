package com.example.supplychain;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of("application", "supply-chain-demo", "version", "1.0.0");
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }

    @GetMapping("/info")
    public Map<String, String> info() {
        return Map.of(
            "application", "supply-chain-demo",
            "version", "1.0.0",
            "javaVersion", System.getProperty("java.version")
        );
    }
}
