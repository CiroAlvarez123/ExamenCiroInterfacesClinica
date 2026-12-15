package org.example.examencirointerfacesclinica.service;

import org.example.examencirointerfacesclinica.DAO.MascotaDAO;
import org.example.examencirointerfacesclinica.models.Mascota;
import org.example.examencirointerfacesclinica.models.Visita;
import javafx.beans.property.SimpleIntegerProperty;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class MascotaService {

    private final MascotaDAO dao = new MascotaDAO();
    private final SimpleIntegerProperty cambios =
            new SimpleIntegerProperty(0);

    public List<Mascota> listar() {
        return dao.listar();
    }

    public List<Mascota> buscar(String nombre, String especie) {

        List<Mascota> resultado = new ArrayList<>();

        for (Mascota mascota : dao.listar()) {

            boolean coincideNombre =
                    mascota.getNombre().toLowerCase()
                            .contains(nombre.toLowerCase());

            boolean coincideEspecie =
                    especie == null ||
                            especie.equals("Todas") ||
                            mascota.getEspecie().equals(especie);

            if (coincideNombre && coincideEspecie) {
                resultado.add(mascota);
            }
        }

        return resultado;
    }

    public int proximoId() {
        return dao.proximoId();
    }

    public void alta(String nombre,
                     String especie,
                     LocalDate nacimiento,
                     String dueno,
                     String telefono) {

        if (nombre.trim().isEmpty() ||
                especie == null ||
                dueno.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Nombre, especie y dueño son obligatorios."
            );
        }

        if (!telefono.matches("[0-9]*")) {

            throw new IllegalArgumentException(
                    "El teléfono solo admite números."
            );
        }

        Mascota mascota = new Mascota(
                dao.generarId(),
                nombre.trim(),
                especie,
                nacimiento,
                dueno.trim(),
                telefono
        );

        dao.guardar(mascota);

        notificarCambio();
    }

    public int numeroVisitas(Mascota mascota) {

        return mascota.getVisitas().size();
    }

    public int numeroVisitasClinica() {

        int contador = 0;

        for (Mascota mascota : dao.listar()) {

            contador += numeroVisitas(mascota);
        }

        return contador;
    }

    public void registrarVisita(Mascota mascota,
                                LocalDate fecha,
                                String motivo,
                                double importe) {

        if (fecha == null || motivo.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Introduce la fecha y el motivo."
            );
        }

        if (!Double.isFinite(importe) || importe < 0) {

            throw new IllegalArgumentException(
                    "El importe debe ser válido y no negativo."
            );
        }

        Visita visita = new Visita(
                dao.generarIdVisita(),
                fecha,
                motivo.trim(),
                importe
        );

        dao.guardarVisita(mascota, visita);

        notificarCambio();
    }

    public SimpleIntegerProperty cambiosProperty() {
        return cambios;
    }

    private void notificarCambio() {
        cambios.set(cambios.get() + 1);
    }

    public void eliminar(Mascota mascota) {

        dao.eliminar(mascota);

        notificarCambio();
    }


    public int contarEspecie(String especie) {

        int contador = 0;

        for (Mascota mascota : dao.listar()) {

            if (mascota.getEspecie().equals(especie)) {
                contador++;
            }
        }

        return contador;
    }

    public double totalMascota(Mascota mascota) {

        double total = 0;

        for (Visita visita : mascota.getVisitas()) {
            total += visita.getImporte();
        }

        return total;
    }

    public double totalClinica() {

        double total = 0;

        for (Mascota mascota : dao.listar()) {
            total += totalMascota(mascota);
        }

        return total;
    }
}