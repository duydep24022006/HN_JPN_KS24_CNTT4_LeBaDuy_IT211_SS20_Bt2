package com.example.bt1.model.dto.response;

import lombok.*;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiDataResponse<T> {

    private boolean success;
    private String message;
    private T data;
    private int status;

    public static <T> ApiDataResponse<T> success(String message, T data) {
        return ApiDataResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .status(HttpStatus.OK.value())
                .build();
    }

    public static <T> ApiDataResponse<T> created(String message, T data) {
        return ApiDataResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .status(HttpStatus.CREATED.value())
                .build();
    }

    public static <T> ApiDataResponse<T> error(String message, HttpStatus status) {
        return ApiDataResponse.<T>builder()
                .success(false)
                .message(message)
                .data(null)
                .status(status.value())
                .build();
    }
}
