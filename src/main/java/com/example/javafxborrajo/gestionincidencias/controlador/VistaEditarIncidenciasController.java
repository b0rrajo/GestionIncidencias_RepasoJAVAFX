package com.example.javafxborrajo.gestionincidencias.controlador;

import com.example.javafxborrajo.gestionincidencias.modelo.Incidencia;
import com.example.javafxborrajo.gestionincidencias.vista.VistaEditarIncidencias;

public class VistaEditarIncidenciasController {
    private VistaEditarIncidencias vista;
    private Incidencia incidencia;
    public VistaEditarIncidenciasController(VistaEditarIncidencias v, Incidencia m){
        vista = v;
        incidencia = m;
        cargarDatos();
    }

    private void cargarDatos() {
        vista.getTxtId().setText(String.valueOf(incidencia.getId()));
        vista.getTxtEquipo().setText(incidencia.getTitulo());
        vista.getTxtEquipo().setText(incidencia.getEquipo());
        vista.getCmbPrioridad().setValue(incidencia.getPrioridad());
        vista.getChkResuelto().setSelected(incidencia.isResuelta());

    }
}
