package com.tken.myen.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tken.myen.dto.ApiResponse;
import com.tken.myen.dto.auth.AuthResponse;
import com.tken.myen.dto.auth.LoginRequest;
import com.tken.myen.dto.auth.RegisterRequest;
import com.tken.myen.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse data = authService.register(request);
        ApiResponse<AuthResponse> body = ApiResponse.<AuthResponse>builder()
            .status(HttpStatus.CREATED.value())
            .message("Register successful")
            .data(data)
            .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse data = authService.login(request);
        ApiResponse<AuthResponse> body = ApiResponse.<AuthResponse>builder()
            .status(HttpStatus.OK.value())
            .message("Login successful")
            .data(data)
            .build();
        return ResponseEntity.ok(body); 
    }
}
