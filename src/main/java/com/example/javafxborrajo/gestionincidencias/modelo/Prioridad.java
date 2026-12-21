package com.example.javafxborrajo.gestionincidencias.modelo;

public enum Prioridad {
    Baja("Baja"), Media("Media"), Alta("Alta"), Critica("Crítica");

    private final String nivel;

    Prioridad(String etiqueta) {
        this.nivel = etiqueta;
    }

    @Override
    public String toString() {
        return this.nivel;
    }
}
