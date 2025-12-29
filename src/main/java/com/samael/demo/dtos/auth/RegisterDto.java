package com.samael.demo.dtos.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterDto {

    @Schema(description = "Cédula del usuario (10 dígitos numéricos)", example = "1234567890", pattern = "^[0-9]{10}$")
    @NotBlank(message = "La cédula es requerida")
    @Pattern(regexp = "^[0-9]{10}$", message = "La cédula debe tener 10 dígitos numéricos")
    private String cedula;

    @Schema(description = "Primer nombre del usuario", example = "Juan")
    @NotBlank(message = "El primer nombre es requerido")
    private String primerNombre;

    @Schema(description = "Segundo nombre del usuario (opcional)", example = "Carlos")
    private String segundoNombre;

    @Schema(description = "Primer apellido del usuario", example = "Pérez")
    @NotBlank(message = "El primer apellido es requerido")
    private String primerApellido;

    @Schema(description = "Segundo apellido del usuario (opcional)", example = "González")
    private String segundoApellido;

    @Schema(description = "Email del usuario", example = "juan.perez@email.com", format = "email")
    @NotBlank(message = "El email es requerido")
    @Email(message = "El email no es válido")
    private String email;

    @Schema(description = "Contraseña del usuario", example = "MiPassword123!", minLength = 8, format = "password")
    @NotBlank(message = "El password es requerido")
    @Size(min = 8, message = "El password debe tener al menos 8 caracteres")
    private String passwordHash;

    @Schema(description = "Confirmación de la contraseña", example = "MiPassword123!", format = "password")
    @NotBlank(message = "Debes comprobar tu password")
    private String confirmPassword;

    @Schema(description = "ID del género (1: Masculino, 2: Femenino, 3: Otro)", example = "1", allowableValues = { "1",
            "2", "3" })
    @NotNull(message = "Tu género es requerido")
    @Min(value = 1, message = "Género inválido")
    @Max(value = 3, message = "Género inválido")
    private Integer genero;
}
