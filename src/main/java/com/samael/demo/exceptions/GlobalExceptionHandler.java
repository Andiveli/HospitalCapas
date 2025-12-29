package com.samael.demo.exceptions;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import com.samael.demo.dtos.common.ResponseApi;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseApi<Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        List<String> messages = ex.getBindingResult().getAllErrors().stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.toList());

        ResponseApi<Object> response = ResponseApi.validationError(messages);
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ResponseApi<Object>> handleResponseStatusException(ResponseStatusException ex) {
        return ResponseEntity.status(ex.getStatusCode())
                .body(ResponseApi.error(ex.getReason()));
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ResponseApi<Object>> handleConflictException(ConflictException ex) {
        return ResponseEntity.status(ex.getHttpStatus())
                .body(ResponseApi.conflict(ex.getMessage()));
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ResponseApi<Object>> handleBadRequestException(BadRequestException ex) {
        return ResponseEntity.status(ex.getHttpStatus())
                .body(ResponseApi.error(ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseApi<Object>> handleGenericException(Exception ex) {
        return ResponseEntity.internalServerError()
                .body(ResponseApi.error("Internal server error"));
    }
}
