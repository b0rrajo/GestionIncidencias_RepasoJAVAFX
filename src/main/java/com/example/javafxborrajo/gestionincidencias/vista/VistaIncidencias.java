package com.example.javafxborrajo.gestionincidencias.vista;

import com.example.javafxborrajo.gestionincidencias.modelo.Incidencia;
import com.example.javafxborrajo.gestionincidencias.modelo.Prioridad;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;


public class VistaIncidencias extends BorderPane {
    private TextField txtTitulo;
    private TextField txtEquipo;
    private ComboBox<Prioridad> cmbPrioridad;
    private CheckBox chkResuelta;
    private Button btnAnadir;

    private TableView<Incidencia> tblIncidencias;

    private Button btnMarcarResuelta, btnEliminar, btnCargarDatosPorDefecto, btnListarNoResueltas, btnEditarIncidencia;

    public VistaIncidencias() {
        VBox panelFormulario = crearFormulario();
        this.setLeft(panelFormulario);
        VBox panelTabla = crearPanelTabla();
        this.setCenter(panelTabla);

    }

    private VBox crearPanelTabla() {
        VBox panelTabla = new VBox(10);
        panelTabla.setSpacing(10);
        panelTabla.setPadding(new Insets(10,10,10,10));
        tblIncidencias = new TableView<>();

        TableColumn<Incidencia, Integer> colId = new TableColumn<>("id");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        TableColumn<Incidencia, String> colTitulo = new TableColumn<>("titulo");
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        TableColumn<Incidencia, String> colEquipo = new TableColumn<>("equipo");
        colEquipo.setCellValueFactory(new PropertyValueFactory<>("equipo"));
        TableColumn<Incidencia, Prioridad> colPrioridad = new TableColumn<>("prioridad");
        colPrioridad.setCellValueFactory(new PropertyValueFactory<>("prioridad"));
        TableColumn<Incidencia, Boolean> colResuelta = new TableColumn<>("resuelta");
        colResuelta.setCellValueFactory(new PropertyValueFactory<>("resuelta"));

        tblIncidencias.getColumns().addAll(colId,colTitulo,colEquipo,colPrioridad,colResuelta);

        HBox panelBotones = crearBotonera();
        panelTabla.getChildren().addAll(
                tblIncidencias,
                panelBotones
        );
        return  panelTabla;
    }

    private HBox crearBotonera() {
        HBox panelBotones = new HBox(10);
        panelBotones.setSpacing(10);
        panelBotones.setPadding(new Insets(10,10,10,10));
        btnMarcarResuelta = new Button("Marcar como resuelto");
        btnEliminar = new Button("Eliminar selecionados");
        btnCargarDatosPorDefecto = new Button("Cargar como resuelto");
        btnListarNoResueltas = new Button("Listar como resuelto");
        btnEditarIncidencia = new Button("Editar Incidencia");
        panelBotones.getChildren().addAll(
                btnMarcarResuelta,
                btnEliminar,
                btnCargarDatosPorDefecto,
                btnListarNoResueltas,
                btnEditarIncidencia
        );
        return panelBotones;
    }

    private VBox crearFormulario() {
        VBox panelFormulario = new VBox(20);
        panelFormulario.setPadding(new Insets(10,10,10,10));
        Label lblCabecera = new Label("Nueva Incidencia");
        Label lblTitulo = new Label("Titulo");
        Label lblEquipo = new Label("Equipo");
        Label lblPrioridad = new Label("Prioridad");
        Label lblResuelta = new Label("Resuelta");
        txtTitulo = new TextField();
        txtEquipo = new TextField();
        cmbPrioridad = new ComboBox<>();
        chkResuelta = new CheckBox("Resuelta");
        btnAnadir = new Button("Anadir");

        panelFormulario.getChildren().addAll(
                lblCabecera,
                lblTitulo, txtTitulo,
                lblEquipo, txtEquipo,
                lblPrioridad, cmbPrioridad,
                lblResuelta, chkResuelta, btnAnadir
        );

        return panelFormulario;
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

    public CheckBox getChkResuelta() {
        return chkResuelta;
    }

    public Button getBtnAnadir() {
        return btnAnadir;
    }

    public TableView<Incidencia> getTblIncidencias() {
        return tblIncidencias;
    }

    public Button getBtnMarcarResuelta() {
        return btnMarcarResuelta;
    }

    public Button getBtnEliminar() {
        return btnEliminar;
    }

    public Button getBtnCargarDatosPorDefecto() {
        return btnCargarDatosPorDefecto;
    }

    public Button getBtnListarNoResueltas() {
        return btnListarNoResueltas;
    }

    public Button getBtnEditarIncidencia() {
        return btnEditarIncidencia;
    }
}
