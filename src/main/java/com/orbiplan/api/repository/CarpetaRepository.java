package com.orbiplan.api.repository;

import com.orbiplan.api.models.entities.Carpeta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarpetaRepository extends JpaRepository<Carpeta, Long> {
    List<Carpeta> findByEspacioTrabajoIdEspacio(Long idEspacio);
}