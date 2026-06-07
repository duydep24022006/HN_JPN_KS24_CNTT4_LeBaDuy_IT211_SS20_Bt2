package com.example.bt1;

import com.example.bt1.model.entity.Employee;
import com.example.bt1.model.entity.Role;
import com.example.bt1.repository.EmployeeRepository;
import com.example.bt1.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;


import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (roleRepository.findByRoleName("ROLE_ADMIN").isEmpty()) {
            roleRepository.save(Role.builder().roleName("ROLE_ADMIN").build());
        }

        if (roleRepository.findByRoleName("ROLE_USER").isEmpty()) {
            roleRepository.save(Role.builder().roleName("ROLE_USER").build());
        }

        if (employeeRepository.findByUsername("admin").isEmpty()) {
            Role adminRole = roleRepository.findByRoleName("ROLE_ADMIN").orElseThrow();
            Role userRole = roleRepository.findByRoleName("ROLE_USER").orElseThrow();

            Employee admin = Employee.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("123456"))
                    .active(true)
                    .roles(Set.of(adminRole, userRole))
                    .build();

            employeeRepository.save(admin);
        }

        if (employeeRepository.findByUsername("user").isEmpty()) {
            Role userRole = roleRepository.findByRoleName("ROLE_USER").orElseThrow();

            Employee user = Employee.builder()
                    .username("user")
                    .password(passwordEncoder.encode("123456"))
                    .active(true)
                    .roles(Set.of(userRole))
                    .build();

            employeeRepository.save(user);
        }
    }
}
