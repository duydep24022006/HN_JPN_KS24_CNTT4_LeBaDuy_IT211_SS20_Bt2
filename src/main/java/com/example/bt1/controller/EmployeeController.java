package com.example.bt1.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.example.bt1.model.dto.response.ApiDataResponse;
import com.example.bt1.model.dto.response.EmployeeResponse;
import com.example.bt1.service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping("/me")
    public ApiDataResponse<EmployeeResponse> me(Authentication authentication) {
        return ApiDataResponse.success(
                "Thông tin nhân viên hiện tại",
                employeeService.getCurrentEmployee(authentication.getName())
        );
    }

    @GetMapping
    public ApiDataResponse<List<EmployeeResponse>> getAll() {
        return ApiDataResponse.success(
                "Danh sách nhân viên",
                employeeService.getAllEmployees()
        );
    }
}
