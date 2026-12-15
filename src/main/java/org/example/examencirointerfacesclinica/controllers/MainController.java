package org.example.examencirointerfacesclinica.controllers;

import org.example.examencirointerfacesclinica.App;
import org.example.examencirointerfacesclinica.models.Mascota;
import org.example.examencirointerfacesclinica.service.MascotaService;
import org.example.examencirointerfacesclinica.Navigation;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import java.io.IOException;
import java.time.LocalDate;
import javafx.scene.Parent;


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
    private Label lblPerros;

    @FXML
    private Label lblGatos;

    @FXML
    private Label lblConejos;

    @FXML
    private Label lblAves;

    @FXML
    private Label lblTotalClinica;

    @FXML
    private Label lblVisitasClinica;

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

        actualizarResumen();

        service.cambiosProperty().addListener(
                (observable, anterior, nuevo) -> {

                    actualizarListado();

                    actualizarResumen();
                }
        );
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
    private void actualizarResumen() {

        lblPerros.setText(
                "Perros: " + service.contarEspecie("Perro")
        );

        lblGatos.setText(
                "Gatos: " + service.contarEspecie("Gato")
        );

        lblConejos.setText(
                "Conejos: " + service.contarEspecie("Conejo")
        );

        lblAves.setText(
                "Aves: " + service.contarEspecie("Ave")
        );

        lblVisitasClinica.setText(
                "Visitas totales: " +
                        service.numeroVisitasClinica()
        );

        lblTotalClinica.setText(
                "Total facturado: " +
                        service.totalClinica() + " €"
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
        }
    }
    @FXML
    private void abrirAlta() throws IOException {

        FXMLLoader loader =
                Navigation.cargar("alta.fxml");

        Stage propietario = (Stage)
                tablaMascotas.getScene().getWindow();

        Navigation.abrirModal(
                propietario,
                loader.load(),
                "Alta de mascota"
        );
    }

    @FXML
    private void abrirFicha() throws IOException {

        Mascota seleccionada =
                tablaMascotas.getSelectionModel()
                        .getSelectedItem();

        if (seleccionada == null) {

            Navigation.error("Selecciona una mascota.");

            return;
        }

        FXMLLoader loader =
                Navigation.cargar("ficha.fxml");

        Parent root = loader.load();

        FichaController controlador =
                loader.getController();

        controlador.cargarMascota(seleccionada);

        Stage propietario = (Stage)
                tablaMascotas.getScene().getWindow();

        Navigation.abrirModal(
                propietario,
                root,
                "Ficha de mascota"
        );
    }
}