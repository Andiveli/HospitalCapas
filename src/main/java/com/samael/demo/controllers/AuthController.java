package com.samael.demo.controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.samael.demo.dtos.auth.RegisterDto;
import com.samael.demo.dtos.common.ResponseApi;
import com.samael.demo.entities.User;
import com.samael.demo.services.auth.IAuthService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/auth")
@Tag(name = "Autenticación", description = "Endpoints para registro y confirmación de usuarios del sistema hospitalario")
public class AuthController {

    @Autowired
    private IAuthService authService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar nuevo usuario", description = "Registra un nuevo paciente o médico en el sistema hospitalario. Envía email de confirmación.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuario creado exitosamente", content = @Content(schema = @Schema(implementation = ResponseApi.class), mediaType = "application/json")),
            @ApiResponse(responseCode = "400", description = "Error de validación en los datos del formulario"),
            @ApiResponse(responseCode = "409", description = "El email o cédula ya están registrados"),
    })
    public ResponseApi<Object> register(@Valid @RequestBody RegisterDto user) {
        authService.verificarCedula(user.getCedula());
        authService.compararPassword(user.getPasswordHash(), user.getConfirmPassword());
        authService.noExisteUser(user.getEmail());
        User created = this.authService.crearUserDesdeDto(user);
        authService.guardar(created, false);
        return ResponseApi.success("User registered successfully");
    }

    @GetMapping("confirmar/{token}")
    @Operation(summary = "Confirmar email de usuario", description = "Confirma el email del usuario usando el token enviado por correo electrónico")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario confirmado exitosamente", content = @Content(schema = @Schema(implementation = Map.class), mediaType = "application/json")),
            @ApiResponse(responseCode = "400", description = "Token inválido o expirado"),
    })
    public Map<String, String> confirmarUsuario(
            @Parameter(description = "Token de confirmación enviado por email", required = true) @PathVariable String token) {
        User user = this.authService.confirmByToken(token);
        this.authService.validarTokenExp(user);
        user.setToken(null);
        user.setTokenExpiracion(null);
        user.setVerificado(true);
        this.authService.guardar(user, false);
        return Map.of("message", "User confirmed successfully");
    }
}
