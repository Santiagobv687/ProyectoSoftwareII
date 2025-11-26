module com.example.proyectosoftwareii {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.proyectosoftwareii to javafx.fxml;
    opens com.example.proyectosoftwareii.controller to javafx.fxml;
    exports com.example.proyectosoftwareii;
}