package com.orbiplan.api.models.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "tareas")
public class Tarea {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    private String prioridad;

    @Column(name = "fecha_vencimiento")
    private String fechaVencimiento;

    @ManyToOne
    @JoinColumn(name = "espacio_id", nullable = true)
    private EspacioTrabajo espacioTrabajo;

    public Tarea() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getPrioridad() { return prioridad; }
    public void setPrioridad(String prioridad) { this.prioridad = prioridad; }

    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public EspacioTrabajo getEspacioTrabajo() { return espacioTrabajo; }
    public void setEspacioTrabajo(EspacioTrabajo espacioTrabajo) { this.espacioTrabajo = espacioTrabajo; }
}