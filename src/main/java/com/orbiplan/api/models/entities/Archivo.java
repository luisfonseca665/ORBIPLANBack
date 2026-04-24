package com.orbiplan.api.models.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "archivos")
public class Archivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_archivo")
    private Long idArchivo;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "carpeta_id")
    private Carpeta carpeta;

    @ManyToOne
    @JoinColumn(name = "tarea_id")
    private Tarea tarea;

    @Column(name = "nombre_original", nullable = false, length = 255)
    private String nombreOriginal;

    @Column(name = "ruta_fisica", nullable = false, length = 500)
    private String rutaFisica;

    @Column(name = "tipo_mime", length = 50)
    private String tipoMime;

    @Column(name = "tamano_mb", precision = 6, scale = 2)
    private BigDecimal tamanoMb;

    public Archivo() {}

    public Long getIdArchivo() { return idArchivo; }
    public void setIdArchivo(Long idArchivo) { this.idArchivo = idArchivo; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Carpeta getCarpeta() { return carpeta; }
    public void setCarpeta(Carpeta carpeta) { this.carpeta = carpeta; }

    public Tarea getTarea() { return tarea; }
    public void setTarea(Tarea tarea) { this.tarea = tarea; }

    public String getNombreOriginal() { return nombreOriginal; }
    public void setNombreOriginal(String nombreOriginal) { this.nombreOriginal = nombreOriginal; }

    public String getRutaFisica() { return rutaFisica; }
    public void setRutaFisica(String rutaFisica) { this.rutaFisica = rutaFisica; }

    public String getTipoMime() { return tipoMime; }
    public void setTipoMime(String tipoMime) { this.tipoMime = tipoMime; }

    public BigDecimal getTamanoMb() { return tamanoMb; }
    public void setTamanoMb(BigDecimal tamanoMb) { this.tamanoMb = tamanoMb; }
}