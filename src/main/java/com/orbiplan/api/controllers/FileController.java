package com.orbiplan.api.controllers;

import com.orbiplan.api.services.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/archivos")
public class FileController {

    @Autowired
    private FileStorageService fileStorageService;

    @PostMapping("/subir")
    public ResponseEntity<?> subirArchivo(@RequestParam("file") MultipartFile file) {
        try {
            // El tamaño límite de 100MB ya lo controla Spring Boot vía properties [cite: 271]
            String rutaGuardada = fileStorageService.guardarArchivoFisico(file);

            // Aquí llamarías a otro servicio para guardar los metadatos en MySQL usando ArchivoRepository

            return ResponseEntity.ok("Archivo guardado exitosamente en: " + rutaGuardada);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error al subir archivo: " + e.getMessage());
        }
    }
}