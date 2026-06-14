package com.harsh.expense_tracker.service;

import com.harsh.expense_tracker.dto.LoginRequest;
import com.harsh.expense_tracker.dto.LoginResponse;
import com.harsh.expense_tracker.dto.RegisterRequest;
import com.harsh.expense_tracker.dto.RegisterResponse;
import com.harsh.expense_tracker.dto.UserProfileResponse;

public interface UserService {

    RegisterResponse register(
            RegisterRequest request
    );

    LoginResponse login(
            LoginRequest request
    );

    UserProfileResponse getProfile(
            String email
    );
}