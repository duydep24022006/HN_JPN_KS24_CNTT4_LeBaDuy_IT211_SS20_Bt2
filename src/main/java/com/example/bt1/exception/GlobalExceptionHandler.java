package com.example.bt1.exception;

import com.example.bt1.model.dto.response.ApiDataResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApiException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiDataResponse<?> handleApiException(ApiException ex) {
        return ApiDataResponse.error(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiDataResponse<?> handleException(Exception ex) {
        return ApiDataResponse.error(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
