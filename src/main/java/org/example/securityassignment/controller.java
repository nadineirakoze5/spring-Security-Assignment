package org.example.securityassignment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controller {

    @GetMapping
    public String home() {
        return "Welcome to the Spring Security Lab!";
    }

    @GetMapping("/user")
    public String userPage() {
        return "Hello USER! You are logged in as a USER.";
    }

    @GetMapping("/admin")
    public String adminPage() {
        return "Hello ADMIN! You are logged in as an ADMIN.";
    }
}
