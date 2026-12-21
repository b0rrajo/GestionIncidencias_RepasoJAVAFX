package com.example.javafxborrajo.gestionincidencias.controlador;

import com.example.javafxborrajo.gestionincidencias.modelo.Incidencia;
import com.example.javafxborrajo.gestionincidencias.vista.VistaEditarIncidencias;
import javafx.stage.Stage;

public class VistaEditarIncidenciasController {
    private VistaEditarIncidencias vista;
    private Incidencia incidencia;
    public VistaEditarIncidenciasController(VistaEditarIncidencias v, Incidencia m){
        vista = v;
        incidencia = m;
        cargarDatos();
        inicializarEventos();
    }
    private void inicializarEventos(){
        vista.getBtnGuardar().setOnAction(event -> guardarIncidencia());
        vista.getBtnCancelar().setOnAction(event -> cerrar());
    }

    private void guardarIncidencia() {
        incidencia.setTitulo(vista.getTxtTitulo().getText());
        incidencia.setEquipo(vista.getTxtEquipo().getText());
        incidencia.setPrioridad(vista.getCmbPrioridad().getValue());
        incidencia.setResuelta(vista.getChkResuelto().isSelected());
        cerrar();
    }

    private void cerrar() {
        Stage stage = (Stage)vista.getScene().getWindow();
        stage.close();
    }

    private void cargarDatos() {
        vista.getTxtId().setText(String.valueOf(incidencia.getId()));
        vista.getTxtTitulo().setText(incidencia.getTitulo());
        vista.getTxtEquipo().setText(incidencia.getEquipo());
        vista.getCmbPrioridad().setValue(incidencia.getPrioridad());
        vista.getChkResuelto().setSelected(incidencia.isResuelta());

    }
}
