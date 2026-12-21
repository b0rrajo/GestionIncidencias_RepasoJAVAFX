package com.example.javafxborrajo.gestionincidencias.controlador;

import com.example.javafxborrajo.gestionincidencias.modelo.ListaIncidencias;
import com.example.javafxborrajo.gestionincidencias.modelo.Prioridad;
import com.example.javafxborrajo.gestionincidencias.vista.VistaIncidencias;

public class VistaIncidenciasController {
    private ListaIncidencias listaIncidencias;
    private VistaIncidencias vistaIncidencias;

    public VistaIncidenciasController(ListaIncidencias listaIncidencias, VistaIncidencias vistaIncidencias) {
        this.listaIncidencias = listaIncidencias;
        this.vistaIncidencias = vistaIncidencias;
    }
    private void inicializarDatos(){
        //cargar datos en combobox y tableview
        vistaIncidencias.getCmbPrioridad().getItems().setAll(Prioridad.values());
        vistaIncidencias.getTblIncidencias().setItems(listaIncidencias.getListaIncidencias());
    }
}
