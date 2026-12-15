package org.example.examencirointerfacesclinica.service;

import org.example.examencirointerfacesclinica.DAO.MascotaDAO;
import org.example.examencirointerfacesclinica.models.Mascota;
import org.example.examencirointerfacesclinica.models.Visita;
import javafx.beans.property.SimpleIntegerProperty;
import java.util.ArrayList;
import java.util.List;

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