package com.example.javafxborrajo.gestionincidencias;

import com.example.javafxborrajo.gestionincidencias.controlador.VistaIncidenciasController;
import com.example.javafxborrajo.gestionincidencias.modelo.ListaIncidencias;
import com.example.javafxborrajo.gestionincidencias.vista.VistaIncidencias;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class GestorIncidenciasApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        VistaIncidencias vista = new VistaIncidencias();
        ListaIncidencias modelo = new ListaIncidencias();
        VistaIncidenciasController ctlVista = new VistaIncidenciasController(modelo, vista);

        Scene scene = new Scene(vista);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
