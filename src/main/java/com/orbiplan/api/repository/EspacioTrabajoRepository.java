package com.orbiplan.api.repository;

import com.orbiplan.api.models.entities.EspacioTrabajo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EspacioTrabajoRepository extends JpaRepository<EspacioTrabajo, Long> {
    List<EspacioTrabajo> findByCreadorIdUsuario(Long idCreador);
}