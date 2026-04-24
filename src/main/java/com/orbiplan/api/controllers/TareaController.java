package com.orbiplan.api.controllers;

import com.orbiplan.api.models.entities.Tarea;
import com.orbiplan.api.services.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/tareas")
@CrossOrigin(origins = "http://localhost:5173")
public class TareaController {

    @Autowired
    private TareaService tareaService;

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(tareaService.listarTodas());
    }

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Tarea tarea) {
        Tarea guardada = tareaService.guardar(tarea);
        return ResponseEntity.ok(Map.of(
                "mensaje", "Tarea creada con éxito",
                "id", guardada.getId()
        ));
    }
}