package com.example.app.controller;

import com.example.app.dto.*;
import com.example.app.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody RegisterRequest request) {
        UserResponse registeredUser = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("User registered successfully", registeredUser));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        return ResponseEntity.ok(ApiResponse.ok("Login successful", response));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<ApiResponse<Void>> forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
        authService.processForgotPassword(request);
        // Return generic message to prevent email enumeration attacks
        return ResponseEntity.ok(ApiResponse.ok("If that email address exists in our database, we will send a password reset link"));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<ApiResponse<Void>> resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        authService.resetPassword(request);
        return ResponseEntity.ok(ApiResponse.ok("Password has been reset successfully. You can now login with your new password."));
    }

    @GetMapping("/verify-token")
    public ResponseEntity<ApiResponse<Map<String, Boolean>>> verifyToken(@RequestParam("token") String token) {
        boolean valid = authService.verifyResetToken(token);
        return ResponseEntity.ok(ApiResponse.ok("Token verification status", Map.of("valid", valid)));
    }

    @GetMapping("/validate-jwt")
    public ResponseEntity<ApiResponse<Map<String, Object>>> validateJwt(
            @RequestHeader(value = "Authorization", required = false) String authHeader
    ) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Missing or invalid Authorization header", Map.of("valid", false)));
        }
        String jwt = authHeader.substring(7);
        boolean isValid = authService.validateJwt(jwt);
        if (!isValid) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiResponse.error("JWT is invalid or expired", Map.of("valid", false)));
        }
        String username = authService.getUsernameFromJwt(jwt);
        return ResponseEntity.ok(ApiResponse.ok("JWT is valid", Map.of("valid", true, "username", username)));
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<ApiResponse<Map<String, String>>> refreshToken(
            @RequestHeader(value = "Authorization", required = false) String authHeader
    ) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Missing or invalid Authorization header"));
        }
        String jwt = authHeader.substring(7);
        String newToken = authService.refreshToken(jwt);
        return ResponseEntity.ok(ApiResponse.ok("Token refreshed successfully", Map.of("token", newToken, "type", "Bearer")));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout() {
        return ResponseEntity.ok(ApiResponse.ok("Logged out successfully"));
    }
}
