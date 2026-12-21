package com.example.javafxborrajo.gestionincidencias.modelo;

import javax.swing.*;

public class Incidencia {
    private int id;
    private String titulo;
    private String equipo;
    private String incidencia;
    private Prioridad prioridad;
    private boolean resuelta;

    public Incidencia(int id, String titulo, String equipo, Prioridad prioridad, boolean resuelta) {
        this.id = id;
        this.titulo = titulo;
        this.equipo = equipo;
        this.incidencia = incidencia;
        this.prioridad = prioridad;
        this.resuelta = resuelta;
    }

    public boolean isResuelta() {
        return resuelta;
    }

    public void setResuelta(boolean resuelta) {
        this.resuelta = resuelta;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
    }

    public String getIncidencia() {
        return incidencia;
    }

    public void setIncidencia(String incidencia) {
        this.incidencia = incidencia;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Incidencia{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", equipo='" + equipo + '\'' +
                ", incidencia='" + incidencia + '\'' +
                ", prioridad=" + prioridad +
                ", resuelta=" + resuelta +
                '}';
    }
}
