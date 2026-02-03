package org.example.securitystudy.service;

import lombok.RequiredArgsConstructor;
import org.example.securitystudy.domain.Role;
import org.example.securitystudy.domain.User;
import org.example.securitystudy.dto.LoginRequest;
import org.example.securitystudy.dto.LoginResponse;
import org.example.securitystudy.dto.SignupRequest;
import org.example.securitystudy.repository.UserRepository;
import org.example.securitystudy.security.JwtTokenProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;

    // 회원가입
    public User signup(SignupRequest request) {
        // 1. 중복체크
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("이미 존재하는 사용자입니다.");
        }

        // 2. User 객체 생성
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setRole(Role.USER);

        // 3. 저장
        return userRepository.save(user);
    }

    // 로그인
    public LoginResponse login(LoginRequest request) {
        // 1. 인증
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // 2. JWT 인증
        User user = userRepository.findByUsername(request.getUsername()).get();
        String token = jwtTokenProvider.createToken(
                user.getUsername(),
                user.getPassword()
        );

        return new LoginResponse(
                "로그인 성공",
                token
        );
    }
}
