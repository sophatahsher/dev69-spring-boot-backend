package com.example.dev69;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Dev69Application {

    public static void main(String[] args) {
        SpringApplication.run(Dev69Application.class, args);
    }
}
