package com.orbiplan.api.repository;

import com.orbiplan.api.models.entities.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByEspacioTrabajoIdEspacio(Long idEspacio);
}