package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // You can define a controller as a static inner class for quick testing
    @RestController
    public static class HelloController {

        @GetMapping("/")
        public String home() {
            return "Hello, Spring Boot is running!";
        }
    }
}
