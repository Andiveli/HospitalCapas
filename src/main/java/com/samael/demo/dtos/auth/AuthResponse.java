package com.samael.demo.dtos.auth;

import com.samael.demo.dtos.common.ApiResponse;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Respuesta de registro de usuario")
public class AuthResponse {
    
    @Schema(description = "Mensaje de respuesta", example = "User registered successfully")
    private String message;
    
    @Schema(description = "Indica si la operación fue exitosa", example = "true")
    private boolean success;
    
    public AuthResponse(String message, boolean success) {
        this.message = message;
        this.success = success;
    }
    
    public String getMessage() {
        return message;
    }
    
    public boolean isSuccess() {
        return success;
    }
}