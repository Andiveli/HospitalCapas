package com.samael.demo.services.auth;

import com.samael.demo.dtos.auth.RegisterDto;
import com.samael.demo.entities.User;
import com.samael.demo.entities.Genero;

public interface IAuthService {
    String generarToken();

    void noExisteUser(String email);

    void compararPassword(String password, String password2);

    User guardar(User user, boolean enviarEmail);

    User enviarRecuperacionEmail(User user);

    User crearUsuarioToken(RegisterDto usuario);

    Genero getGeneroById(Integer id);

    void registrar(RegisterDto registerDto);

    void update(User user);

    String hashPassword(String password);

    User confirmByToken(String token);

    User getByEmail(String email);

    User confirmUser(String email);

    User validarUsername(String username, String password);

    User crearUserDesdeDto(RegisterDto userDto);

    String generarJwt(String email);

    void validarTokenExp(User user);

    void getProfile(String email);

    String cacheKey(String email);

    void verificarCedula(String cedula);

}
