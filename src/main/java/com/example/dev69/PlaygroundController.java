package com.example.dev69;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("playground")
public class PlaygroundController {
    @GetMapping("/check-health")
    public String checkHealth() {
        return "I'm a live!";
    }
}
