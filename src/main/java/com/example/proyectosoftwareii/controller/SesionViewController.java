package com.example.proyectosoftwareii.controller;

import com.example.proyectosoftwareii.model.entidades.Usuario;
import com.example.proyectosoftwareii.model.factory.ModelFactoryController;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class SesionViewController {

    @FXML
    private TextField txtCorreo;

    @FXML
    private Button txtIniciarSesion;

    private ModelFactoryController modelFactory;

    @FXML
    public void initialize() {
        modelFactory = ModelFactoryController.getInstance();

        txtIniciarSesion.setOnAction(event -> procesarInicioSesion());
    }

    @FXML
    private void procesarInicioSesion() {

        String correo = txtCorreo.getText().trim();

        if (correo.isEmpty()) {
            mostrarAlerta("Campo vacío", "Por favor ingrese un correo electrónico.");
            return;
        }

        if (!correo.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            mostrarAlerta("Correo inválido", "Ingrese un correo electrónico válido.");
            return;
        }

        // 1. Buscar si el usuario ya existe
        Usuario encontrado = modelFactory.buscarUsuarioPorCorreo(correo);


        if (encontrado != null) {
            modelFactory.setUsuarioActual(encontrado);
            mostrarAlerta("Bienvenido", "Inicio de sesión exitoso.");
            cerrarVentana();
            return;
        }

        // 2. SI NO EXISTE → REGISTRAR AUTOMÁTICAMENTE
        Usuario nuevo = modelFactory.crearUsuario(
                correo.split("@")[0], // Usamos el nombre antes del @
                correo,
                "Desconocido"
        );
        modelFactory.setUsuarioActual(nuevo);
        mostrarAlerta("Cuenta creada",
                "Hemos creado tu cuenta con el correo: " + nuevo.getCorreo());

        cerrarVentana();
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void cerrarVentana() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/proyectosoftwareii/inicioView.fxml"));
            Parent root = loader.load();

            // Obtener el Stage actual
            Stage stage = (Stage) txtIniciarSesion.getScene().getWindow();

            // Reemplazar escena
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
