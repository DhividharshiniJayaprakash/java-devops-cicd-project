package com.example.student_management;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Welcome to Student Management Application!";
    }

    @GetMapping("/health")
    public String health() {
        return "Application is Running Successfully!";
    }
}