package com.example.proyectosoftwareii.controller;

import com.example.proyectosoftwareii.model.factory.ModelFactoryController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.time.LocalDate;

public class InicioViewController {

    @FXML
    private RadioButton MascotasSi;

    @FXML
    private Spinner<Integer> SpinnerAdultos;

    @FXML
    private Spinner<Integer> SpinnerHabitaciones;

    @FXML
    private Spinner<Integer> SpinnerNinos;

    @FXML
    private Button btnBuscar;

   @FXML
   private CheckBox checkAptosEnteros;

    @FXML
    private CheckBox checkVuelos;

    @FXML
    private ToggleGroup mascotas;

    @FXML
    private RadioButton mascotasNo;

    @FXML
    private TextField txtDestino;

    @FXML
    private DatePicker txtFechaEntrada;

    @FXML
    private DatePicker txtFechaSalida;

    @FXML
    private Button txtNombreUsuario;

    private ModelFactoryController modelFactory;


    // =============================================================
    //                   MÉTODO PRINCIPAL DE INICIALIZACIÓN
    // =============================================================
    @FXML
    public void initialize() {
        modelFactory = ModelFactoryController.getInstance();
        txtNombreUsuario.setText(modelFactory.getUsuarioActual().getNombre());
        configurarSpinners();
        configurarDatePickers();
        configurarValidaciones();
    }

    // =============================================================
    //                         SPINNERS
    // =============================================================
    private void configurarSpinners() {

        SpinnerAdultos.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 2)
        );

        SpinnerNinos.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 0)
        );

        SpinnerHabitaciones.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 1)
        );

        SpinnerAdultos.setEditable(true);
        SpinnerNinos.setEditable(true);
        SpinnerHabitaciones.setEditable(true);
    }

    // =============================================================
    //                      DATE PICKERS
    // =============================================================
    private void configurarDatePickers() {

        LocalDate hoy = LocalDate.now();
        txtFechaEntrada.setValue(hoy);
        txtFechaSalida.setValue(hoy.plusDays(1));

        // Bloquear fechas anteriores a hoy en Fecha Entrada
        txtFechaEntrada.setDayCellFactory(disablePastDates(hoy));

        // Bloquear fechas anteriores a la fecha de entrada para Fecha Salida
        txtFechaSalida.setDayCellFactory(disableBeforeEntrada());

        // Listeners para actualizar restricciones dinámicamente
        txtFechaEntrada.valueProperty().addListener((obs, oldDate, newDate) -> {
            if (newDate != null) {
                if (txtFechaSalida.getValue().isBefore(newDate)) {
                    txtFechaSalida.setValue(newDate.plusDays(1));
                }
                txtFechaSalida.setDayCellFactory(disableBeforeEntrada());
            }
        });

        txtFechaSalida.valueProperty().addListener((obs, oldDate, newDate) -> {
            if (newDate != null && txtFechaEntrada.getValue() != null) {
                if (newDate.isBefore(txtFechaEntrada.getValue())) {
                    txtFechaSalida.setValue(txtFechaEntrada.getValue().plusDays(1));
                }
            }
        });
    }

    /** Deshabilita todas las fechas anteriores a "minDate" */
    private Callback<DatePicker, DateCell> disablePastDates(LocalDate minDate) {
        return datePicker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                if (date.isBefore(minDate)) {
                    setDisable(true);
                    setStyle("-fx-background-color: #f4b6b6;");
                }
            }
        };
    }

    /** Deshabilita fechas anteriores a la fecha de entrada */
    private Callback<DatePicker, DateCell> disableBeforeEntrada() {
        return datePicker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);

                LocalDate entrada = txtFechaEntrada.getValue();
                if (entrada != null && date.isBefore(entrada.plusDays(1))) {
                    setDisable(true);
                    setStyle("-fx-background-color: #f2c4c4;");
                }
            }
        };
    }

    // =============================================================
    //                       VALIDACIONES
    // =============================================================
    private void configurarValidaciones() {

        btnBuscar.setOnAction(event -> {

            String destino = txtDestino.getText().trim();

            if (destino.isEmpty()) {
                mostrarAlerta(
                        "Destino vacío",
                        "Por favor, ingrese un destino antes de buscar."
                );
                return;
            }

            LocalDate entrada = txtFechaEntrada.getValue();
            LocalDate salida = txtFechaSalida.getValue();

            if (entrada == null || salida == null) {
                mostrarAlerta("Fechas inválidas", "Debe seleccionar ambas fechas.");
                return;
            }

            if (salida.isBefore(entrada)) {
                mostrarAlerta(
                        "Rango de fechas incorrecto",
                        "La fecha de salida no puede ser anterior a la de entrada."
                );
                txtFechaSalida.setValue(entrada.plusDays(1));
                return;
            }

            // Si todo está bien, puedes proceder con la búsqueda
            System.out.println("Datos válidos. Ejecutando búsqueda...");
        });
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    @FXML
    private void abrirVentanaSesion() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/proyectosoftwareii/sesionView.fxml"));
            Parent root = loader.load();

            // Obtener el Stage actual
            Stage stage = (Stage) btnBuscar.getScene().getWindow();

            // Reemplazar escena
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
