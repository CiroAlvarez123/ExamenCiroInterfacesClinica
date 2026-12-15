package org.example.examencirointerfacesclinica.controllers;

import org.example.examencirointerfacesclinica.App;
import org.example.examencirointerfacesclinica.models.Mascota;
import org.example.examencirointerfacesclinica.service.MascotaService;
import org.example.examencirointerfacesclinica.Navigation;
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


        choiceEspecie.setItems(
                FXCollections.observableArrayList(
                        "Todas", "Perro", "Gato", "Conejo", "Ave"
                )
        );

        choiceEspecie.setValue("Todas");


        txtBuscar.textProperty().addListener(
                (observable, anterior, nuevo) -> {
                    actualizarListado();
                }
        );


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

    @FXML
    private void borrarMascota() {

        Mascota seleccionada =
                tablaMascotas.getSelectionModel()
                        .getSelectedItem();

        if (seleccionada == null) {

            Navigation.error("Selecciona una mascota.");

            return;
        }

        if (Navigation.confirmar(
                "¿Deseas eliminar a " +
                        seleccionada.getNombre() + "?")) {

            service.eliminar(seleccionada);

            actualizarListado();
        }
    }
}