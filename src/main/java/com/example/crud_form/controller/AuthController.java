package com.example.crud_form.controller;

import com.example.crud_form.config.JwtService;
import com.example.crud_form.dto.LoginRequest;
import com.example.crud_form.dto.UserResponse;
import com.example.crud_form.entity.User;
import com.example.crud_form.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;
    private final UserRepository userRepository;

    public AuthController(AuthenticationManager authenticationManager,
                          UserDetailsService userDetailsService,
                          JwtService jwtService,
                          UserRepository userRepository) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        String token = jwtService.generateToken(Collections.emptyMap(), userDetails);

        User user = userRepository.findByEmail(request.getEmail()).orElseThrow();

        UserResponse response = new UserResponse();
        response.setToken(token);
        response.setEmail(user.getEmail());
        response.setFirstname(user.getFirstName());
        response.setLastname(user.getLastName());
        response.setRole(user.getRole().name());

        return ResponseEntity.ok(response);
    }
}
