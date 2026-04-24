package com.orbiplan.api.controllers;

import com.orbiplan.api.models.entities.Usuario;
import com.orbiplan.api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/me")
    public ResponseEntity<?> obtenerPerfilActual() {
        // Obtenemos el email del usuario que el JwtAuthFilter puso en el contexto
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        return usuarioRepository.findByEmail(email)
                .map(usuario -> {
                    // Quitamos el password por seguridad antes de enviarlo
                    usuario.setPasswordHash(null);
                    return ResponseEntity.ok(usuario);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}