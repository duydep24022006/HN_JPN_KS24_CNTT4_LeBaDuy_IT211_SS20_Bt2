package com.example.bt1.controller;

import com.example.bt1.model.dto.request.LoginRequest;
import com.example.bt1.model.dto.request.LogoutRequest;
import com.example.bt1.model.dto.request.RefreshRequest;
import com.example.bt1.model.dto.request.RegisterRequest;
import com.example.bt1.model.dto.response.ApiDataResponse;
import com.example.bt1.model.dto.response.AuthResponse;
import com.example.bt1.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiDataResponse<AuthResponse> register(@RequestBody RegisterRequest request) {
        return ApiDataResponse.created(
                "Đăng ký thành công",
                authService.register(request)
        );
    }

    @PostMapping("/login")
    public ApiDataResponse<AuthResponse> login(@RequestBody LoginRequest request) {
        return ApiDataResponse.success(
                "Đăng nhập thành công",
                authService.login(request)
        );
    }

    @PostMapping("/refresh")
    public ApiDataResponse<AuthResponse> refresh(@RequestBody RefreshRequest request) {
        return ApiDataResponse.success(
                "Làm mới token thành công",
                authService.refresh(request)
        );
    }

    @PostMapping("/logout")
    public ApiDataResponse<String> logout(@RequestBody LogoutRequest request) {
        return ApiDataResponse.success(
                "Logout thành công",
                authService.logout(request)
        );
    }
}
