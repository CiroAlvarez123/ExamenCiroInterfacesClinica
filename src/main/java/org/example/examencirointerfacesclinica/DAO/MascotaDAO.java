package org.example.examencirointerfacesclinica.DAO;


import org.example.examencirointerfacesclinica.models.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAO {

    private List<Mascota> mascotas = new ArrayList<>();
    private int siguienteId = 7;
    private int siguienteIdVisita = 5;

    public MascotaDAO() {

        Mascota m1 = new Mascota(
                1, "Toby", "Perro",
                LocalDate.of(2020, 3, 10),
                "Ana López", "611111111"
        );

        Mascota m2 = new Mascota(
                2, "Max", "Perro",
                LocalDate.of(2021, 5, 12),
                "Pedro Ruiz", "622222222"
        );

        Mascota m3 = new Mascota(
                3, "Luna", "Gato",
                LocalDate.of(2022, 6, 8),
                "Laura Díaz", "633333333"
        );

        Mascota m4 = new Mascota(
                4, "Milo", "Gato",
                LocalDate.of(2023, 2, 15),
                "Mario Pérez", "644444444"
        );

        Mascota m5 = new Mascota(
                5, "Nube", "Conejo",
                LocalDate.of(2024, 1, 20),
                "Lucía Martín", "655555555"
        );

        Mascota m6 = new Mascota(
                6, "Coco", "Conejo",
                LocalDate.of(2025, 4, 5),
                "Carlos García", "666666666"
        );

        m1.addVisita(new Visita(
                1, LocalDate.of(2026, 11, 12),
                "Vacunación", 35
        ));

        m1.addVisita(new Visita(
                2, LocalDate.of(2026, 10, 5),
                "Revisión", 45
        ));

        m2.addVisita(new Visita(
                3, LocalDate.of(2026, 9, 10),
                "Revisión", 25
        ));

        m3.addVisita(new Visita(
                4, LocalDate.of(2026, 11, 20),
                "Tratamiento", 45
        ));

        mascotas.add(m1);
        mascotas.add(m2);
        mascotas.add(m3);
        mascotas.add(m4);
        mascotas.add(m5);
        mascotas.add(m6);
    }
    public int proximoId() {
        return siguienteId;
    }

    public int generarIdVisita() {
        return siguienteIdVisita++;
    }

    public void guardarVisita(Mascota mascota, Visita visita) {
        mascota.addVisita(visita);
    }

    public int generarId() {
        return siguienteId++;
    }

    public void guardar(Mascota mascota) {
        mascotas.add(mascota);
    }

    public List<Mascota> listar() {
        return mascotas;
    }

    public void eliminar(Mascota mascota) {
        mascotas.remove(mascota);
    }
}
