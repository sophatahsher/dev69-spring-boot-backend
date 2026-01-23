package com.example.dev69.user;


import com.example.dev69.user.dto.CreateUserRequest;
import com.example.dev69.user.dto.UserResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponse> create(
       @Valid @RequestBody CreateUserRequest request
    ) {
        var saved = userService.create(request);
        return ResponseEntity
                .created(URI.create("/api/v1/users/" + saved.id()))
                .body(saved);
    }
}
