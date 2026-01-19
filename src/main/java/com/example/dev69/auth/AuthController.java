package com.example.dev69.auth;

import com.example.dev69.auth.dto.RefreshTokenRequest;
import com.example.dev69.security.JwtService;
import io.jsonwebtoken.Claims;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final JwtService jwtService;
    private final String demoUsername;
    private final String demoPassword;
    private final List<String> demoRoles;

    public AuthController(JwtService jwtService,
                          @Value("${app.demo.username}") String demoUsername,
                          @Value("${app.demo.password}") String demoPassword,
                          @Value("${app.demo.roles}") String demoRolesCsv) {
        this.jwtService = jwtService;
        this.demoUsername = demoUsername;
        this.demoPassword = demoPassword;
        this.demoRoles = Arrays.stream(demoRolesCsv.split(",")).map(String::trim).toList();
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest req) {
        // 🔐 LOG ROLES
        log.info("Auth Login: USER: '{}', PASSWORD: {}", req.getUsername(), req.getPassword());
        if (!demoUsername.equals(req.getUsername()) || !demoPassword.equals(req.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }

        // 🔐 LOG ROLES
        log.info("User '{}' logged in with roles {}", demoUsername, demoRoles);

        String accessToken = jwtService.generateToken(demoUsername, demoRoles);
        String refreshToken = jwtService.generateRefreshToken(demoUsername);

        return new LoginResponse(accessToken, refreshToken, demoRoles);
    }

    @PostMapping("/refresh")
    public LoginResponse refresh(@RequestBody RefreshTokenRequest req) {

        Claims claims = jwtService.parseClaims(req.getRefreshToken());
        String username = claims.getSubject();

        if (!demoUsername.equals(username)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid refresh token");
        }

        log.info("Refreshing token for user '{}'", username);

        String newAccessToken = jwtService.generateToken(username, demoRoles);
        String newRefreshToken = jwtService.generateRefreshToken(username);

        return new LoginResponse(newAccessToken, newRefreshToken, demoRoles);
    }

    @GetMapping("/me")
    public Object me(Authentication auth) {
        if (auth == null) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Not authenticated");
        return new Object() {
            public final String username = auth.getName();
            public final Object authorities = auth.getAuthorities();
        };
    }
}