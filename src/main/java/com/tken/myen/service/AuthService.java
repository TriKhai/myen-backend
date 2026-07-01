package com.tken.myen.service;

import com.tken.myen.dto.auth.AuthResponse;
import com.tken.myen.dto.auth.LoginRequest;
import com.tken.myen.dto.auth.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    
}