package org.example.securitystudy.controller;

import org.example.securitystudy.domain.Role;
import org.example.securitystudy.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.example.securitystudy.repository.UserRepository;


@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserRepository userRepository;

    @PostMapping("/signup")
    public User signup(@RequestBody User user) {
        user.setRole(Role.USER);
        return userRepository.save(user);
    }
}
