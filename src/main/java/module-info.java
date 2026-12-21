module com.example.javafxborrajo.gestionincidencias {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.javafxborrajo.gestionincidencias to javafx.fxml;
    opens com.example.javafxborrajo.gestionincidencias.controlador to javafx.fxml;
    opens com.example.javafxborrajo.gestionincidencias.modelo to javafx.base;
    opens com.example.javafxborrajo.gestionincidencias.vista to javafx.base;
    exports com.example.javafxborrajo.gestionincidencias;
}