package org.example.examencirointerfacesclinica.service;

import org.example.examencirointerfacesclinica.DAO.MascotaDAO;
import org.example.examencirointerfacesclinica.models.Mascota;

import java.util.ArrayList;
import java.util.List;

public class MascotaService {

    private final MascotaDAO dao = new MascotaDAO();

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

    public void eliminar(Mascota mascota) {
        dao.eliminar(mascota);
    }
}