package com.example.bt1.service;


import com.example.bt1.model.dto.response.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse getCurrentEmployee(String username);

    List<EmployeeResponse> getAllEmployees();
}
