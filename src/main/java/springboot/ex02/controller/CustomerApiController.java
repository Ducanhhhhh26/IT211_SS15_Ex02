package springboot.ex02.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerApiController {

    @GetMapping
    public ResponseEntity<Map<String, String>> listCustomers() {
        return ResponseEntity.ok(Map.of("message", "Protected customer data"));
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> createCustomer(@RequestBody(required = false) Map<String, Object> payload) {
        String name = payload != null && payload.get("name") != null
                ? payload.get("name").toString()
                : "unknown";

        return ResponseEntity.ok(Map.of(
                "message", "Customer created",
                "name", name));
    }
}

