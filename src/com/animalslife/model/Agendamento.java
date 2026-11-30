package com.animalslife.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Agendamento {
    private final int id;
    private final int animalId;
    private final int veterinarioId;
    private final LocalDate data;
    private final LocalTime horario;
    private String status;

    public Agendamento(int id, int animalId, int veterinarioId,
                       LocalDate data, LocalTime horario, String status) {
        this.id = id;
        this.animalId = animalId;
        this.veterinarioId = veterinarioId;
        this.data = data;
        this.horario = horario;
        this.status = status;
    }

    public int getId() { return id; }
    public int getAnimalId() { return animalId; }
    public int getVeterinarioId() { return veterinarioId; }
    public LocalDate getData() { return data; }
    public LocalTime getHorario() { return horario; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "ID: " + id + " | Animal ID: " + animalId + " | Veterinário ID: "
                + veterinarioId + " | " + data + " às " + horario + " | " + status;
    }
}
