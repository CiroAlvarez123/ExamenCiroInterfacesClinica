package org.example.examencirointerfacesclinica.service;


import org.example.examencirointerfacesclinica.DAO.MascotaDAO;
import org.example.examencirointerfacesclinica.models.Mascota;

import java.util.List;

public class MascotaService {

    private final MascotaDAO dao = new MascotaDAO();

    public List<Mascota> listar() {
        return dao.listar();
    }
}