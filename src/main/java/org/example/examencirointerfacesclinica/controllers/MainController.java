package org.example.examencirointerfacesclinica.controllers;

import org.example.examencirointerfacesclinica.App;
import org.example.examencirointerfacesclinica.models.Mascota;
import org.example.examencirointerfacesclinica.service.MascotaService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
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

        actualizarListado();
    }

    private void actualizarListado() {

        tablaMascotas.setItems(
                FXCollections.observableArrayList(
                        service.listar()
                )
        );
    }
}