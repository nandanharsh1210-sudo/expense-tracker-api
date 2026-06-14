package com.harsh.expense_tracker.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.harsh.expense_tracker.dto.LoginRequest;
import com.harsh.expense_tracker.dto.LoginResponse;
import com.harsh.expense_tracker.dto.RegisterRequest;
import com.harsh.expense_tracker.dto.RegisterResponse;
import com.harsh.expense_tracker.dto.UserProfileResponse;
import com.harsh.expense_tracker.entity.Role;
import com.harsh.expense_tracker.entity.User;
import com.harsh.expense_tracker.jwt.JwtUtil;
import com.harsh.expense_tracker.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public RegisterResponse register(
            RegisterRequest request
    ) {

        if (userRepository.findByEmail(
                request.getEmail()
        ).isPresent()) {

            throw new RuntimeException(
                    "Email already exists"
            );
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .role(Role.USER)
                .build();

        User savedUser =
                userRepository.save(user);

        return RegisterResponse.builder()
                .id(savedUser.getId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .role(savedUser.getRole())
                .build();
    }

    @Override
    public LoginResponse login(
            LoginRequest request
    ) {

        User user = userRepository.findByEmail(
                request.getEmail()
        ).orElseThrow(() ->
                new RuntimeException(
                        "Invalid Email or Password"
                )
        );

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )) {

            throw new RuntimeException(
                    "Invalid Email or Password"
            );
        }

        String token =
                jwtUtil.generateToken(
                        user.getEmail()
                );

        return new LoginResponse(token);
    }

    @Override
    public UserProfileResponse getProfile(
            String email
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        )
                );

        return UserProfileResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }
}