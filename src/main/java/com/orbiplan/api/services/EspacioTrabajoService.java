package com.orbiplan.api.services;

import com.orbiplan.api.models.entities.EspacioTrabajo;
import com.orbiplan.api.repository.EspacioTrabajoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EspacioTrabajoService {
    @Autowired private EspacioTrabajoRepository repository;

    public EspacioTrabajo crear(EspacioTrabajo espacio) {
        return repository.save(espacio);
    }

    public List<EspacioTrabajo> listarPorCreador(Long idUsuario) {
        return repository.findByCreadorIdUsuario(idUsuario);
    }
}