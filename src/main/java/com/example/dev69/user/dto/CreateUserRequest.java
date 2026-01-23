package com.example.dev69.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
    @NotBlank(message = "username must not be blank")
    @Size(min = 3, max = 30)
    String username,

    @NotBlank(message = "password must not be blank")
    @Size(min = 8, max = 100)
    String password
) {}