package com.samael.demo.dtos.common;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseApi<T> {

    private boolean success;
    private String message;
    private List<String> messages;
    private T data;
    private String error;
    private Integer statusCode;

    private ResponseApi() {
    }

    // Métodos estáticos para respuestas comunes
    public static <T> ResponseApi<T> success(T data, String message) {
        ResponseApi<T> response = new ResponseApi<>();
        response.success = true;
        response.message = message;
        response.data = data;
        return response;
    }

    public static <T> ResponseApi<T> success(String message) {
        ResponseApi<T> response = new ResponseApi<>();
        response.success = true;
        response.message = message;
        return response;
    }

    public static <T> ResponseApi<T> error(String error) {
        ResponseApi<T> response = new ResponseApi<>();
        response.success = false;
        response.error = error;
        return response;
    }

    public static <T> ResponseApi<T> validationError(List<String> messages) {
        ResponseApi<T> response = new ResponseApi<>();
        response.success = false;
        response.messages = messages;
        response.error = "Bad Request";
        response.statusCode = 400;
        return response;
    }

    public static <T> ResponseApi<T> conflict(String message) {
        ResponseApi<T> response = new ResponseApi<>();
        response.success = false;
        response.message = message;
        response.error = "Conflict";
        response.statusCode = 409;
        return response;
    }
}
