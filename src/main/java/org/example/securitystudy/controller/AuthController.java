package org.example.securitystudy.controller;

import lombok.RequiredArgsConstructor;
import org.example.securitystudy.domain.User;
import org.example.securitystudy.dto.LoginRequest;
import org.example.securitystudy.dto.LoginResponse;
import org.example.securitystudy.dto.SignupRequest;
import org.example.securitystudy.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup")
    public User signup(@RequestBody SignupRequest request) {
        return authService.signup(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
