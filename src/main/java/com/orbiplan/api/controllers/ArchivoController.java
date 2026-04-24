package com.orbiplan.api.controllers;

import com.orbiplan.api.services.ArchivoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/archivos")
@CrossOrigin(origins = "http://localhost:5173") // Refuerzo de CORS
public class ArchivoController {

    @Autowired
    private ArchivoService archivoService;

    @PostMapping("/upload")
    public ResponseEntity<?> subirArchivo(@RequestParam("file") MultipartFile file) {
        Map<String, String> respuesta = new HashMap<>();
        try {
            if (file.isEmpty()) {
                respuesta.put("error", "El archivo está vacío");
                return ResponseEntity.badRequest().body(respuesta);
            }

            String nombreArchivo = archivoService.guardarArchivo(file);

            // Devolvemos un JSON real
            respuesta.put("mensaje", "Archivo subido con éxito");
            respuesta.put("nombre", nombreArchivo);
            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            respuesta.put("error", "Error al subir: " + e.getMessage());
            return ResponseEntity.internalServerError().body(respuesta);
        }
    }

    @GetMapping
    public ResponseEntity<?> listarMisArchivos() {
        // Asegúrate de que listarTodo() devuelva una List<String> o List<Objeto>
        return ResponseEntity.ok(archivoService.listarTodo());
    }
}