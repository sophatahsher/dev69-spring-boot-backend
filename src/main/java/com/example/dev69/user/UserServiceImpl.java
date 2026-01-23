package com.example.dev69.user;

import com.example.dev69.user.dto.CreateUserRequest;
import com.example.dev69.user.dto.UserResponse;
import com.example.dev69.user.exception.UsernameAlreadyExistsException;
import com.example.dev69.user.schema.User;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponse create(CreateUserRequest request) {
        // 1. Fast pre-check (user-friendly error)
        if (userRepository.existsByUsername(request.username())) {
            throw new UsernameAlreadyExistsException();
        }

        try {
            // 2. Hash Password
            String hashPwd = passwordEncoder.encode(request.password());

            // 3. Save User
            User saved = userRepository.save(new User(null, request.username(), hashPwd));

            return new UserResponse(saved.getId(), saved.getUsername());

        } catch (DataIntegrityViolationException ex) {
            throw new UsernameAlreadyExistsException();
        }
    }
}