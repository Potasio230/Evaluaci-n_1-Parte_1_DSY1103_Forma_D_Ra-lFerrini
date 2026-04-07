package com.duoc.FixNow.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Incidencia {
//Raúl Ferrini
    @Id
    private Integer id;
    private String titulo;
    private String descripcion;
    private Boolean estado;
    private String prioridad;
    private String usuarioReportante;
    private String fecha;

    //Constructor vacio

    public Incidencia() {
    }


    //Constructor normal


    public Incidencia(Integer id, String titulo, String descripcion, Boolean estado, String prioridad, String usuarioReportante, String fecha) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.prioridad = prioridad;
        this.usuarioReportante = usuarioReportante;
        this.fecha = fecha;
    }

    //Getters y Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getUsuarioReportante() {
        return usuarioReportante;
    }

    public void setUsuarioReportante(String usuarioReportante) {
        this.usuarioReportante = usuarioReportante;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}
