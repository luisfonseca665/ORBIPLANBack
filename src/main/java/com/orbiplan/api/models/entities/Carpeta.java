package com.orbiplan.api.models.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "carpetas")
public class Carpeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_carpeta")
    private Long idCarpeta;

    @ManyToOne
    @JoinColumn(name = "espacio_id", nullable = false)
    private EspacioTrabajo espacioTrabajo;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @PrePersist
    protected void onCreate() { fechaCreacion = LocalDateTime.now(); }

    public Carpeta() {}

    public Long getIdCarpeta() { return idCarpeta; }
    public void setIdCarpeta(Long idCarpeta) { this.idCarpeta = idCarpeta; }

    public EspacioTrabajo getEspacioTrabajo() { return espacioTrabajo; }
    public void setEspacioTrabajo(EspacioTrabajo espacioTrabajo) { this.espacioTrabajo = espacioTrabajo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
}