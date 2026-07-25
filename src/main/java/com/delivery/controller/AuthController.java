package com.delivery.controller;

import com.delivery.dto.AuthRequest;
import com.delivery.dto.AuthResponse;
import com.delivery.entity.UserCredentials;
import com.delivery.repository.UserCredentialsRepository;
import com.delivery.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserCredentialsRepository userCredentialsRepository;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        UserCredentials user = userCredentialsRepository.findByPhone(request.getPhone())
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Неверный пароль");
        }

        String token = jwtService.generateToken(user.getPhone(), user.getRole());
        return new AuthResponse(token, user.getRole(), user.getPhone());
    }

    @PostMapping("/register")
    public String register(@RequestBody UserCredentials user) {
        if (userCredentialsRepository.existsById(user.getPhone())) {
            throw new RuntimeException("Пользователь уже существует");
        }
        userCredentialsRepository.save(user);
        return "Пользователь зарегистрирован";
    }
}