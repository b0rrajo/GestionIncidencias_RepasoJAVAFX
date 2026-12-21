package com.example.javafxborrajo.gestionincidencias.controlador;

import com.example.javafxborrajo.gestionincidencias.modelo.Incidencia;
import com.example.javafxborrajo.gestionincidencias.modelo.ListaIncidencias;
import com.example.javafxborrajo.gestionincidencias.modelo.Prioridad;
import com.example.javafxborrajo.gestionincidencias.vista.VistaEditarIncidencias;
import com.example.javafxborrajo.gestionincidencias.vista.VistaIncidencias;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class VistaIncidenciasController {
    private ListaIncidencias listaIncidencias;
    private VistaIncidencias vistaIncidencias;

    public VistaIncidenciasController(ListaIncidencias listaIncidencias, VistaIncidencias vistaIncidencias) {
        this.listaIncidencias = listaIncidencias;
        this.vistaIncidencias = vistaIncidencias;
        inicializarDatos();
        inicializarEventos();
    }

    private void inicializarEventos() {
        vistaIncidencias.getBtnEditarIncidencia().setOnAction(e -> editarIncidencia());

    }

    private void editarIncidencia() {
        Incidencia inci = (Incidencia)vistaIncidencias.getTblIncidencias().getSelectionModel().getSelectedItem();
        if(inci != null){
            System.out.println("abrimos una ventana para..." + inci.getTitulo());
            VistaEditarIncidencias vistaEditar = new VistaEditarIncidencias();
            VistaEditarIncidenciasController vec = new VistaEditarIncidenciasController(vistaEditar, inci);
            Stage stagePrincipal = (Stage)  vistaIncidencias.getScene().getWindow();
            Stage stageEditar = new Stage();
            stageEditar.setScene(new Scene(vistaEditar));
            stageEditar.initOwner(stagePrincipal);
            stageEditar.initModality(Modality.WINDOW_MODAL);
            stageEditar.setTitle("Editar Incidencia");
            stageEditar.showAndWait();

            vistaIncidencias.getTblIncidencias().refresh();
        }
    }

    private void inicializarDatos(){
        //cargar datos en combobox y tableview
        vistaIncidencias.getCmbPrioridad().getItems().setAll(Prioridad.values());
       if (vistaIncidencias.getTblIncidencias() != null) {
           vistaIncidencias.getTblIncidencias().setItems(listaIncidencias.getListaIncidencias());
       }
       else {
           System.out.println("tabla null");
       }
    }
}
