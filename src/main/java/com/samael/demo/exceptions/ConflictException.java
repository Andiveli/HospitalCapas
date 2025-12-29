package com.samael.demo.exceptions;

import org.springframework.http.HttpStatus;

public class ConflictException extends RuntimeException {

    public ConflictException(String message) {
        super(message);
    }

    public HttpStatus getHttpStatus() {
        return HttpStatus.CONFLICT; // 409
    }
}
