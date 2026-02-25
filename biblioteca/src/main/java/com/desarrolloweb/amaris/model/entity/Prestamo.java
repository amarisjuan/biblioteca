package com.desarrolloweb.amaris.model.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="prestamos")
public class Prestamo implements Serializable {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "{NotNull.prestamo.fechaPrestamo}")
    @Column(name = "fecha_prestamo")
    private LocalDate fechaPrestamo;

    @NotNull(message = "{NotNull.prestamo.fechaDevolucion}")
    @Column(name = "fecha_devolucion")
    private LocalDate fechaDevolucion;

    @NotEmpty(message = "{NotEmpty.prestamo.observacion}")
    private String observacion;

    @ManyToOne @JoinColumn(name="libro_id")
    private Libro libro;

    @ManyToOne @JoinColumn(name="usuario_id")
    private Usuario usuario;

    public long getDiasRestantes() {
        return ChronoUnit.DAYS.between(LocalDate.now(), fechaDevolucion);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    
    
}
