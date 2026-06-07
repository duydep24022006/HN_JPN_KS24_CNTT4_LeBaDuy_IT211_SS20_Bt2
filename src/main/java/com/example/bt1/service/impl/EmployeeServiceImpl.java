package com.example.bt1.service.impl;

import com.example.bt1.exception.ApiException;
import com.example.bt1.model.dto.response.EmployeeResponse;
import com.example.bt1.model.entity.Employee;
import com.example.bt1.repository.EmployeeRepository;
import com.example.bt1.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public EmployeeResponse getCurrentEmployee(String username) {
        Employee employee = employeeRepository.findByUsername(username)
                .orElseThrow(() -> new ApiException("Không tìm thấy nhân viên"));

        return mapToResponse(employee);
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private EmployeeResponse mapToResponse(Employee employee) {
        return EmployeeResponse.builder()
                .id(employee.getId())
                .username(employee.getUsername())
                .active(employee.isActive())
                .roles(employee.getRoles()
                        .stream()
                        .map(role -> role.getRoleName())
                        .toList())
                .build();
    }
}
