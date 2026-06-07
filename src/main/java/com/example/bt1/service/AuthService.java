package com.example.bt1.service;


import com.example.bt1.model.dto.request.LoginRequest;
import com.example.bt1.model.dto.request.LogoutRequest;
import com.example.bt1.model.dto.request.RefreshRequest;
import com.example.bt1.model.dto.request.RegisterRequest;
import com.example.bt1.model.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse refresh(RefreshRequest request);

    String logout(LogoutRequest request);
}
