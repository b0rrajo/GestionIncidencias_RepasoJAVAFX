module com.example.javafxborrajo.gestionincidencias {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.javafxborrajo.gestionincidencias to javafx.fxml;
    exports com.example.javafxborrajo.gestionincidencias;
}