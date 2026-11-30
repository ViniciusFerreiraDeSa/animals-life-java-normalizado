package com.animalslife.model;

import java.time.LocalDate;

public class VacinaAplicada {
    private final int id;
    private final int animalId;
    private String nomeVacina;
    private LocalDate dataAplicacao;
    private LocalDate proximaDose;
    private String observacao;

    public VacinaAplicada(int id, int animalId, String nomeVacina,
                          LocalDate dataAplicacao, LocalDate proximaDose, String observacao) {
        this.id = id;
        this.animalId = animalId;
        this.nomeVacina = nomeVacina;
        this.dataAplicacao = dataAplicacao;
        this.proximaDose = proximaDose;
        this.observacao = observacao;
    }

    public int getId() { return id; }
    public int getAnimalId() { return animalId; }
    public String getNomeVacina() { return nomeVacina; }
    public LocalDate getDataAplicacao() { return dataAplicacao; }
    public LocalDate getProximaDose() { return proximaDose; }
    public String getObservacao() { return observacao; }

    @Override
    public String toString() {
        return "Vacina ID: " + id + " | Animal ID: " + animalId + " | " + nomeVacina
                + " | Aplicação: " + dataAplicacao + " | Próxima dose: " + proximaDose
                + " | " + observacao;
    }
}
