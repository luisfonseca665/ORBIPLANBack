package com.orbiplan.api.models.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "notas")
public class Nota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_nota")
    private Long idNota;

    @ManyToOne
    @JoinColumn(name = "carpeta_id", nullable = true)
    private Carpeta carpeta;

    @Column(nullable = false, length = 150)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String contenido;

    public Nota() {}

    public Long getIdNota() { return idNota; }
    public void setIdNota(Long idNota) { this.idNota = idNota; }

    public Carpeta getCarpeta() { return carpeta; }
    public void setCarpeta(Carpeta carpeta) { this.carpeta = carpeta; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }
}