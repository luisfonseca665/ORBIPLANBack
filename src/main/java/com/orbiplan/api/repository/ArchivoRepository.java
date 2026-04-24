package com.orbiplan.api.repository;

import com.orbiplan.api.models.entities.Archivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArchivoRepository extends JpaRepository<Archivo, Long> {
    List<Archivo> findByUsuarioIdUsuario(Long idUsuario);
    List<Archivo> findByCarpetaIdCarpeta(Long idCarpeta);
}