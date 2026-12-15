package org.example.examencirointerfacesclinica.controllers;

import org.example.examencirointerfacesclinica.App;
import org.example.examencirointerfacesclinica.Navigation;
import org.example.examencirointerfacesclinica.service.MascotaService;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AltaController {

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtNombre;

    @FXML
    private ChoiceBox<String> choiceEspecie;

    @FXML
    private DatePicker dateNacimiento;

    @FXML
    private TextField txtDueno;

    @FXML
    private TextField txtTelefono;

    @FXML
    private DatePicker dateUltimaVisita;

    private final MascotaService service = App.getService();

    @FXML
    private void initialize() {

        txtId.setText(
                String.valueOf(service.proximoId())
        );

        choiceEspecie.setItems(
                FXCollections.observableArrayList(
                        "Perro", "Gato", "Conejo", "Ave"
                )
        );

        txtTelefono.textProperty().addListener(
                (observable, anterior, nuevo) -> {

                    if (!nuevo.matches("[0-9]*")) {

                        txtTelefono.setText(anterior);
                    }
                }
        );
    }

    @FXML
    private void guardar() {

        try {

            service.alta(
                    txtNombre.getText(),
                    choiceEspecie.getValue(),
                    dateNacimiento.getValue(),
                    txtDueno.getText(),
                    txtTelefono.getText()
            );

            cerrar();

        } catch (IllegalArgumentException e) {

            Navigation.error(e.getMessage());
        }
    }

    @FXML
    private void cancelar() {
        cerrar();
    }

    private void cerrar() {

        Stage stage = (Stage)
                txtNombre.getScene().getWindow();

        stage.close();
    }
}