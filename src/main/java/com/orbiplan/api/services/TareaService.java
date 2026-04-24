package com.orbiplan.api.services;

import com.orbiplan.api.models.entities.Tarea;
import com.orbiplan.api.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {

    @Autowired
    private TareaRepository tareaRepository;

    public List<Tarea> listarTodas() {
        return tareaRepository.findAll();
    }

    public Tarea guardar(Tarea tarea) {

        return tareaRepository.save(tarea);
    }
}