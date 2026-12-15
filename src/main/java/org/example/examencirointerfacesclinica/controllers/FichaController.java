package org.example.examencirointerfacesclinica.controllers;

import org.example.examencirointerfacesclinica.App;
import org.example.examencirointerfacesclinica.Navigation;
import org.example.examencirointerfacesclinica.models.Mascota;
import org.example.examencirointerfacesclinica.models.Visita;
import org.example.examencirointerfacesclinica.service.MascotaService;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.time.LocalDate;

public class FichaController {

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtEspecie;

    @FXML
    private TextField txtNacimiento;

    @FXML
    private TextField txtDueno;

    @FXML
    private TextField txtTelefono;

    @FXML
    private TextField txtUltimaVisita;

    @FXML
    private Label lblNumeroVisitas;

    @FXML
    private DatePicker dateVisita;

    @FXML
    private TextField txtMotivo;

    @FXML
    private TextField txtImporte;

    @FXML
    private TableView<Visita> tablaVisitas;

    @FXML
    private TableColumn<Visita, LocalDate> colFecha;

    @FXML
    private TableColumn<Visita, String> colMotivo;

    @FXML
    private TableColumn<Visita, Double> colImporte;

    @FXML
    private Label lblTotalMascota;

    private Mascota mascota;

    private final MascotaService service = App.getService();

    @FXML
    private void initialize() {

        colFecha.setCellValueFactory(
                new PropertyValueFactory<>("fecha")
        );

        colMotivo.setCellValueFactory(
                new PropertyValueFactory<>("motivo")
        );

        colImporte.setCellValueFactory(
                new PropertyValueFactory<>("importe")
        );
        dateVisita.setValue(LocalDate.now());
    }

    public void cargarMascota(Mascota mascota) {

        this.mascota = mascota;

        txtId.setText(
                String.valueOf(mascota.getId())
        );

        txtNombre.setText(mascota.getNombre());

        txtEspecie.setText(mascota.getEspecie());

        txtDueno.setText(mascota.getNombreDueno());

        txtTelefono.setText(mascota.getTelefonoDueno());

        if (mascota.getFechaNacimiento() != null) {

            txtNacimiento.setText(
                    mascota.getFechaNacimiento().toString()
            );
        }

        actualizarFicha();
    }

    private void actualizarFicha() {

        tablaVisitas.setItems(
                FXCollections.observableArrayList(
                        mascota.getVisitas()
                )
        );

        if (mascota.getUltimaVisita() != null) {

            txtUltimaVisita.setText(
                    mascota.getUltimaVisita().toString()
            );

        } else {

            txtUltimaVisita.setText("");
        }

        lblNumeroVisitas.setText(
                "Número de visitas: " +
                        service.numeroVisitas(mascota)
        );

        lblTotalMascota.setText(
                "Total facturado: " +
                        service.totalMascota(mascota) + " €"
        );
    }

    @FXML
    private void registrarVisita() {

        try {

            double importe = Double.parseDouble(
                    txtImporte.getText().replace(",", ".")
            );

            service.registrarVisita(
                    mascota,
                    dateVisita.getValue(),
                    txtMotivo.getText(),
                    importe
            );

            actualizarFicha();

            txtMotivo.clear();

            txtImporte.clear();

            dateVisita.setValue(LocalDate.now());

        } catch (NumberFormatException e) {

            Navigation.error(
                    "Introduce un importe numérico."
            );

        } catch (IllegalArgumentException e) {

            Navigation.error(e.getMessage());
        }
    }

    @FXML
    private void borrarFicha() {

        if (Navigation.confirmar(
                "¿Deseas eliminar a " +
                        mascota.getNombre() + "?")) {

            service.eliminar(mascota);

            cerrar();
        }
    }

    @FXML
    private void cerrar() {

        Stage stage = (Stage)
                txtNombre.getScene().getWindow();

        stage.close();
    }
}