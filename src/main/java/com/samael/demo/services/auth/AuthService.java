package com.samael.demo.services.auth;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDateTime;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;

import com.samael.demo.dtos.auth.RegisterDto;
import com.samael.demo.entities.EstadoUsuario;
import com.samael.demo.entities.Genero;
import com.samael.demo.entities.Roles;
import com.samael.demo.entities.User;
import com.samael.demo.exceptions.BadRequestException;
import com.samael.demo.exceptions.ConflictException;
import com.samael.demo.repositories.EstadoUsuarioRepository;
import com.samael.demo.repositories.GeneroRepository;
import com.samael.demo.repositories.RolesRepository;
import com.samael.demo.repositories.UserRepository;

@Service
public class AuthService implements IAuthService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private GeneroRepository generoRepository;
    @Autowired
    private EstadoUsuarioRepository estadoRepo;
    @Autowired
    private RolesRepository rolesRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public String cacheKey(String email) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void compararPassword(String password, String password2) {
        if (password == null || password2 == null || !password.equals(password2)) {
            throw new BadRequestException("Las contraseñas no coinciden");
        }

    }

    @Override
    public User confirmByToken(String token) {
        User existe = userRepository.findByToken(token)
                .orElseThrow(() -> new BadRequestException("Token inválido"));
        return existe;
    }

    @Override
    public User confirmUser(String email) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public User crearUsuarioToken(RegisterDto usuario) {
        User user = User.builder()
                .cedula(usuario.getCedula())
                .primerNombre(usuario.getPrimerNombre())
                .segundoNombre(usuario.getSegundoNombre())
                .primerApellido(usuario.getPrimerApellido())
                .segundoApellido(usuario.getSegundoApellido())
                .email(usuario.getEmail())
                .passwordHash(hashPassword(usuario.getPasswordHash()))
                .fechaCreacion(LocalDateTime.now())
                .token(generarToken())
                .tokenExpiracion(LocalDateTime.now().plusHours(24))
                .build();
        return user;
    }

    @Override
    public User enviarRecuperacionEmail(User user) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public String generarJwt(String email) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public String generarToken() {
        // Para hospital: token único y no predecible con timestamp para auditoría
        return java.util.UUID.randomUUID().toString().replace("-", "") +
                "-" +
                String.format("%016x", System.currentTimeMillis());
    }

    @Override
    public User getByEmail(String email) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void noExisteUser(String email) {
        userRepository.findByEmail(email).ifPresent(u -> {
            throw new ConflictException("Ya existe un usuario con ese email");
        });
    }

    @Override
    public Genero getGeneroById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getGeneroById'");
    }

    @Override
    public void registrar(RegisterDto registerDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'registrar'");
    }

    @Override
    public void update(User user) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public String hashPassword(String password) {
        return passwordEncoder.encode(password);
    }

    @Override
    public User validarUsername(String username, String password) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'validarUsername'");
    }

    @Override
    public void validarTokenExp(User user) {
        if (user.getTokenExpiracion() == null || user.getTokenExpiracion().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("El token ha expirado");
        }
    }

    @Override
    public void getProfile(String email) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getProfile'");
    }

    @Override
    public User guardar(User user, boolean enviarEmail) {
        User saved = userRepository.save(user);
        if (enviarEmail) {
            System.out.println(
                    "Enviando email de confirmación a " + user.getEmail() + " con el token: " + user.getToken());
        }
        return saved;
    }

    @Override
    public User crearUserDesdeDto(RegisterDto usuario) {
        Genero genero = generoRepository.findById(usuario.getGenero())
                .orElseThrow(() -> new BadRequestException("Género no válido"));
        EstadoUsuario estado = estadoRepo.findById(1)
                .orElseThrow(() -> new BadRequestException("Estado de usuario no válido"));
        Roles roles = rolesRepository.findByNombre("paciente")
                .orElseThrow(() -> new BadRequestException("Rol no válido"));
        User user = User.builder()
                .cedula(usuario.getCedula())
                .primerNombre(usuario.getPrimerNombre())
                .segundoNombre(usuario.getSegundoNombre())
                .primerApellido(usuario.getPrimerApellido())
                .segundoApellido(usuario.getSegundoApellido())
                .email(usuario.getEmail())
                .passwordHash(hashPassword(usuario.getPasswordHash()))
                .fechaCreacion(LocalDateTime.now())
                .token(generarToken())
                .tokenExpiracion(LocalDateTime.now().plusHours(24))
                .genero(genero)
                .estado(estado)
                .roles(Set.of(roles))
                .build();
        return user;
    }

    @Override
    public void verificarCedula(String cedula) {
        userRepository.findByCedula(cedula)
                .ifPresent(usuarioExistente -> {
                    throw new ConflictException("La cédula ya está registrada");
                });
    }
}
