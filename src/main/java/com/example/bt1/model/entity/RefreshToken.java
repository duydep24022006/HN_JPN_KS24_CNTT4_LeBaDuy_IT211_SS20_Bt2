package com.example.bt1.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "refresh_tokens")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Setter
@Getter
@Builder
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 2000,nullable = false,unique = true)
    private String token;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    private Instant expiryDate;
    private boolean revoked;
    private Instant createAt;
    private Instant revokedAt;


}
