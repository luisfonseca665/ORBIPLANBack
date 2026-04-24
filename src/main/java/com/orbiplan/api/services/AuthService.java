package com.orbiplan.api.services;

import com.orbiplan.api.config.JwtUtil;
import com.orbiplan.api.dto.requests.LoginRequest;
import com.orbiplan.api.dto.requests.RegistroRequest;
import com.orbiplan.api.dto.responses.AuthResponse;
import com.orbiplan.api.models.entities.Usuario;
import com.orbiplan.api.models.enums.Rol;
import com.orbiplan.api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // EL NUEVO MÉTODO DE REGISTRO
    public String registrar(RegistroRequest request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El correo ya está registrado");
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombre(request.getNombre());
        nuevoUsuario.setEmail(request.getEmail());
        // Aquí ocurre la magia: Spring encripta la contraseña de forma segura
        nuevoUsuario.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        nuevoUsuario.setRol(Rol.valueOf(request.getRol().toUpperCase()));

        usuarioRepository.save(nuevoUsuario);
        return "Usuario registrado exitosamente";
    }

    // TU MÉTODO DE LOGIN INTACTO
    public AuthResponse login(LoginRequest request) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(request.getEmail());

        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            if (passwordEncoder.matches(request.getPassword(), usuario.getPasswordHash())) {
                String token = jwtUtil.generarToken(usuario.getEmail(), usuario.getRol().name());
                return new AuthResponse(token, usuario.getNombre(), usuario.getRol().name());
            }
        }
        throw new RuntimeException("Credenciales inválidas");
    }
}