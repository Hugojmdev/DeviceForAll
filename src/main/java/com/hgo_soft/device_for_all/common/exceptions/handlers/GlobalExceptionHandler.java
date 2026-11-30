package com.hgo_soft.device_for_all.common.exceptions.handlers;

import com.hgo_soft.device_for_all.common.api.errors.ApiError;
import com.hgo_soft.device_for_all.common.api.errors.ValidationApiError;
import com.hgo_soft.device_for_all.common.exceptions.DeviceConflictException;
import com.hgo_soft.device_for_all.common.exceptions.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException ex, HttpServletRequest request) {
        ApiError apiError = ApiError.build(HttpStatus.NOT_FOUND, "Resource Not Found!!!", request.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiError);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationApiError> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request) {
        ValidationApiError validationApiError = ValidationApiError.build(
                HttpStatus.BAD_REQUEST,
                "Validation Error!!!",
                request.getRequestURI(),
                ex.getFieldErrors()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(validationApiError);
    }

    @ExceptionHandler(DeviceConflictException.class)
    public ResponseEntity<ApiError> handleDeviceConflict(DeviceConflictException ex, HttpServletRequest request) {
        ApiError apiError = ApiError.build(
                HttpStatus.CONFLICT,
                "Device Conflict!!!",
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(apiError);
   }

   @ExceptionHandler(HandlerMethodValidationException.class)
   public ResponseEntity<ApiError> handleMethodValidationException(HandlerMethodValidationException ex, HttpServletRequest request) {
        String path = !request.getQueryString().isEmpty() || request.getQueryString() != null
                ? request.getRequestURI() + "?" + request.getQueryString() : request.getRequestURI();
        ApiError apiError = ApiError.build(
                HttpStatus.BAD_REQUEST,
                ex.getAllErrors().getFirst().getDefaultMessage(),
                path
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
   }
}
