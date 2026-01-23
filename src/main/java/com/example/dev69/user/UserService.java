package com.example.dev69.user;

import com.example.dev69.user.dto.CreateUserRequest;
import com.example.dev69.user.dto.UserResponse;

public interface UserService {
    UserResponse create(CreateUserRequest request);
}
