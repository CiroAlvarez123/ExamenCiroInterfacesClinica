package org.example.examencirointerfacesclinica.controllers;

import org.example.examencirointerfacesclinica.App;
import org.example.examencirointerfacesclinica.models.Mascota;
import org.example.examencirointerfacesclinica.service.MascotaService;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class MainController {

    @FXML
    private TableView<Mascota> tablaMascotas;

    @FXML
    private TableColumn<Mascota, String> colNombre;

    @FXML
    private TableColumn<Mascota, String> colEspecie;

    @FXML
    private TableColumn<Mascota, String> colDueno;

    @FXML
    private TableColumn<Mascota, LocalDate> colUltimaVisita;

    @FXML
    private TextField txtBuscar;

    @FXML
    private ChoiceBox<String> choiceEspecie;

    private final MascotaService service = App.getService();

    @FXML
    private void initialize() {

        colNombre.setCellValueFactory(
                new PropertyValueFactory<>("nombre")
        );

        colEspecie.setCellValueFactory(
                new PropertyValueFactory<>("especie")
        );

        colDueno.setCellValueFactory(
                new PropertyValueFactory<>("nombreDueno")
        );

        colUltimaVisita.setCellValueFactory(
                new PropertyValueFactory<>("ultimaVisita")
        );

        // Opciones del desplegable
        choiceEspecie.setItems(
                FXCollections.observableArrayList(
                        "Todas", "Perro", "Gato", "Conejo", "Ave"
                )
        );

        choiceEspecie.setValue("Todas");

        // Escuchar cambios en el campo de búsqueda
        txtBuscar.textProperty().addListener(
                (observable, anterior, nuevo) -> {
                    actualizarListado();
                }
        );

        // Escuchar cambios en el desplegable
        choiceEspecie.getSelectionModel()
                .selectedItemProperty().addListener(
                        (observable, anterior, nuevo) -> {
                            actualizarListado();
                        }
                );

        actualizarListado();
    }

    private void actualizarListado() {

        tablaMascotas.setItems(
                FXCollections.observableArrayList(
                        service.buscar(
                                txtBuscar.getText(),
                                choiceEspecie.getValue()
                        )
                )
        );
    }
}