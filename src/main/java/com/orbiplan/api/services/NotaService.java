package com.orbiplan.api.services;

import com.orbiplan.api.models.entities.Nota;
import com.orbiplan.api.repository.NotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotaService {

    @Autowired
    private NotaRepository notaRepository;

    public List<Nota> listarTodas() {
        return notaRepository.findAll();
    }

    public Nota guardar(Nota nota) {
        // Aquí podrías agregar lógica extra, como validar que el título no sea nulo
        return notaRepository.save(nota);
    }
}