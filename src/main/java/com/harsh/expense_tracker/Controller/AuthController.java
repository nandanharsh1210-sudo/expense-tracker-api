package com.harsh.expense_tracker.controller;

import com.harsh.expense_tracker.dto.LoginRequest;
import com.harsh.expense_tracker.dto.LoginResponse;
import com.harsh.expense_tracker.dto.RegisterRequest;
import com.harsh.expense_tracker.dto.RegisterResponse;
import com.harsh.expense_tracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public RegisterResponse register(
            @RequestBody RegisterRequest request) {

        return userService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        return userService.login(request);
    }
}