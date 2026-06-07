package com.example.bt1.service.impl;
import com.example.bt1.exception.ApiException;
import com.example.bt1.model.entity.Employee;
import com.example.bt1.model.entity.RefreshToken;
import com.example.bt1.repository.RefreshTokenRepository;
import com.example.bt1.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    @Value("${jwt.refresh-expiration}")
    private Long refreshExpiration;

    @Override
    public RefreshToken createRefreshToken(Employee employee) {
        RefreshToken refreshToken = RefreshToken.builder()
                .token(UUID.randomUUID().toString())
                .employee(employee)
                .expiryDate(Instant.now().plusMillis(refreshExpiration))
                .createAt(Instant.now())
                .revoked(false)
                .build();

        return refreshTokenRepository.save(refreshToken);
    }

    @Override
    public RefreshToken verifyRefreshToken(String tokenValue) {
        RefreshToken token = refreshTokenRepository.findByToken(tokenValue)
                .orElseThrow(() -> new ApiException("Refresh token không tồn tại"));

        if (token.isRevoked()) {
            throw new ApiException("Refresh token đã bị thu hồi");
        }

        if (token.getExpiryDate().isBefore(Instant.now())) {
            token.setRevoked(true);
            token.setRevokedAt(Instant.now());
            refreshTokenRepository.save(token);
            throw new ApiException("Refresh token đã hết hạn");
        }

        return token;
    }

    @Override
    public void revokeRefreshToken(RefreshToken token) {
        token.setRevoked(true);
        token.setRevokedAt(Instant.now());
        refreshTokenRepository.save(token);
    }

    @Override
    public void revokeAllEmployeeTokens(Employee employee) {
        refreshTokenRepository.findByEmployeeIdAndRevokedFalse(employee.getId())
                .stream()
                .forEach(token -> {
                    token.setRevoked(true);
                    token.setRevokedAt(Instant.now());
                });
    }
}