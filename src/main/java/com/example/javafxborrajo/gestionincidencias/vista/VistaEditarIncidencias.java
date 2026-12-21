package com.example.javafxborrajo.gestionincidencias.vista;

import com.example.javafxborrajo.gestionincidencias.modelo.Prioridad;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

public class VistaEditarIncidencias extends GridPane {

    private TextField txtId = new TextField();
    private TextField txtTitulo = new TextField();
    private TextField txtEquipo = new TextField();
    private ComboBox<Prioridad> cmbPrioridad = new ComboBox<>();
    private CheckBox chkResuelto = new CheckBox();

    private Button btnGuardar = new Button("Guardar");
    private Button btnCancelar = new Button("Cancelar");

    public VistaEditarIncidencias() {

        setPadding(new Insets(20));
        setHgap(10);
        setVgap(15);
        cmbPrioridad.getItems().addAll(Prioridad.values());

        txtId.setEditable(false);

        add(new Label("ID:"), 0, 0);
        add(txtId, 1, 0);

        add(new Label("Título:"), 0, 1);
        add(txtTitulo, 1, 1);

        add(new Label("Equipo:"), 0, 2);
        add(txtEquipo, 1, 2);

        add(new Label("Prioridad:"), 0, 3);
        add(cmbPrioridad, 1, 3);

        add(new Label("Resuelto:"), 0, 4);
        add(chkResuelto, 1, 4);

        HBox botones = new HBox(10, btnGuardar, btnCancelar);
        botones.setAlignment(Pos.CENTER_RIGHT);

        add(botones, 0, 5, 2, 1);
    }

    public TextField getTxtId() {
        return txtId;
    }

    public TextField getTxtTitulo() {
        return txtTitulo;
    }

    public TextField getTxtEquipo() {
        return txtEquipo;
    }

    public ComboBox<Prioridad> getCmbPrioridad() {
        return cmbPrioridad;
    }

    public CheckBox getChkResuelto() {
        return chkResuelto;
    }

    public Button getBtnGuardar() {
        return btnGuardar;
    }

    public Button getBtnCancelar() {
        return btnCancelar;
    }
}