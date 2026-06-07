package com.example.bt1.controller;

import com.example.bt1.model.dto.response.ApiDataResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/dashboard")
    public ApiDataResponse<String> dashboard() {
        return ApiDataResponse.success(
                "ADMIN truy cập thành công",
                "Đây là trang dashboard admin"
        );
    }
}
