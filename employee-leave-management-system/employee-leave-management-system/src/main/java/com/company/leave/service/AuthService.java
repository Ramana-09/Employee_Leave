package com.company.leave.service;

import com.company.leave.auth.AuthResponse;
import com.company.leave.auth.LoginRequest;
import com.company.leave.auth.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
