package com.example.bt1.service;

import com.example.bt1.model.entity.Employee;
import com.example.bt1.model.entity.RefreshToken;

public interface RefreshTokenService {

    RefreshToken createRefreshToken(Employee employee);

    RefreshToken verifyRefreshToken(String tokenValue);

    void revokeRefreshToken(RefreshToken token);

    void revokeAllEmployeeTokens(Employee employee);
}