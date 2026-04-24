package com.orbiplan.api.controllers;

import com.orbiplan.api.dto.requests.LoginRequest;
import com.orbiplan.api.dto.requests.RegistroRequest;
import com.orbiplan.api.dto.responses.AuthResponse;
import com.orbiplan.api.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // NUEVO ENDPOINT DE REGISTRO
    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody RegistroRequest request) {
        try {
            String mensaje = authService.registrar(request);
            return ResponseEntity.ok(mensaje); // Enviamos texto simple
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ENDPOINT DE LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            AuthResponse response = authService.login(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            // Devolvemos un JSON estructurado para que Vue no tire el error de "Unexpected token C"
            return ResponseEntity.status(401).body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
}