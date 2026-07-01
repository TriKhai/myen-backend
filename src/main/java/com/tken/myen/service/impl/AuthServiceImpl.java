package com.tken.myen.service.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tken.myen.dto.auth.AuthResponse;
import com.tken.myen.dto.auth.LoginRequest;
import com.tken.myen.dto.auth.RegisterRequest;
import com.tken.myen.entity.User;
import com.tken.myen.entity.enums.Role;
import com.tken.myen.exception.InvalidCredentialsException;
import com.tken.myen.exception.UsernameAlreadyExistsException;
import com.tken.myen.repository.UserRepository;
import com.tken.myen.security.JwtUtil;
import com.tken.myen.service.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new UsernameAlreadyExistsException(request.getUsername());
        }

        User user = new User(
            request.getUsername(),
            passwordEncoder.encode(request.getPassword()),
            Role.USER
        );
        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());

        return new AuthResponse(token, user.getUsername(), user.getRole().name());
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );
        } catch (BadCredentialsException e) {
            throw new InvalidCredentialsException(); 
        }

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String role = userDetails.getAuthorities().stream()
            .findFirst()
            .map(a -> a.getAuthority().replace("ROLE_", ""))
            .orElse(Role.USER.name());

        String token = jwtUtil.generateToken(userDetails.getUsername(), role);
        return new AuthResponse(token, userDetails.getUsername(), role);
    }
    
}
