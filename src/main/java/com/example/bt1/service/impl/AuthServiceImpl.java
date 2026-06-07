package com.example.bt1.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.context.SecurityContextHolder;
import com.example.bt1.model.dto.request.*;
import com.example.bt1.model.dto.response.AuthResponse;
import com.example.bt1.exception.ApiException;
import com.example.bt1.model.entity.*;
import com.example.bt1.repository.*;
import com.example.bt1.security.JwtService;
import com.example.bt1.service.*;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final EmployeeRepository employeeRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (employeeRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new ApiException("Username đã tồn tại");
        }

        Role userRole = roleRepository.findByRoleName("ROLE_USER")
                .orElseThrow(() -> new ApiException("ROLE_USER chưa tồn tại"));

        Employee employee = Employee.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .active(true)
                .roles(Set.of(userRole))
                .build();

        employeeRepository.save(employee);

        String accessToken = jwtService.generateAccessToken(employee);
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(employee);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken.getToken())
                .tokenType("Bearer")
                .build();
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        Employee employee = employeeRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ApiException("Không tìm thấy tài khoản"));

        String accessToken = jwtService.generateAccessToken(employee);
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(employee);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken.getToken())
                .tokenType("Bearer")
                .build();
    }

    @Override
    public AuthResponse refresh(RefreshRequest request) {
        RefreshToken oldToken = refreshTokenService.verifyRefreshToken(request.getRefreshToken());

        Employee employee = oldToken.getEmployee();

        refreshTokenService.revokeRefreshToken(oldToken);

        String newAccessToken = jwtService.generateAccessToken(employee);
        RefreshToken newRefreshToken = refreshTokenService.createRefreshToken(employee);

        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(newRefreshToken.getToken())
                .tokenType("Bearer")
                .build();
    }

    @Override
    public String logout(LogoutRequest request) {
        RefreshToken refreshToken = refreshTokenService.verifyRefreshToken(request.getRefreshToken());

        refreshTokenService.revokeAllEmployeeTokens(refreshToken.getEmployee());

        SecurityContextHolder.clearContext();

        return "Đăng xuất thành công";
    }
}
