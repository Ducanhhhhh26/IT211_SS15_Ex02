package springboot.ex02.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody(required = false) Map<String, Object> payload) {
        String username = payload != null && payload.get("username") != null
                ? payload.get("username").toString()
                : "guest";

        return ResponseEntity.ok(Map.of(
                "message", "Register endpoint is public",
                "username", username));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody(required = false) Map<String, Object> payload) {
        String username = payload != null && payload.get("username") != null
                ? payload.get("username").toString()
                : "guest";

        return ResponseEntity.ok(Map.of(
                "message", "Login endpoint is public",
                "username", username,
                "token", "demo-token-for-mobile-client"));
    }
}

