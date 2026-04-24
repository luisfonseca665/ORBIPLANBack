package com.orbiplan.api.controllers;

import com.orbiplan.api.models.entities.Nota;
import com.orbiplan.api.services.NotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/notas")
@CrossOrigin(origins = "http://localhost:5173")
public class NotaController {

    @Autowired
    private NotaService notaService;

    @GetMapping
    public ResponseEntity<?> listar() {
        try {
            return ResponseEntity.ok(notaService.listarTodas());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al obtener las notas", "details", e.getMessage()));
        }
    }

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Nota nota) {
        try {
            // Validación manual preventiva:
            // Si la carpeta es null y en la entidad pusiste nullable = false, esto fallará.
            if (nota.getCarpeta() == null) {
                return ResponseEntity.badRequest().body(Map.of(
                        "error", "La nota debe estar asociada a una carpeta obligatoriamente"
                ));
            }

            Nota guardada = notaService.guardar(nota);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "mensaje", "Nota guardada correctamente",
                    "id", guardada.getIdNota()
            ));

        } catch (Exception e) {
            // Imprime el error real en la consola de IntelliJ para que lo veas
            e.printStackTrace();

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "error", "No se pudo guardar la nota",
                    "details", e.getMessage()
            ));
        }
    }
}