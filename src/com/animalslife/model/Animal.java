package com.animalslife.model;

import java.time.LocalDate;

public class Animal {
    private final int id;
    private final int clienteId;
    private String nome;
    private String especie;
    private String raca;
    private LocalDate dataNascimento;
    private String sexo;

    public Animal(int id, int clienteId, String nome, String especie, String raca,
                  LocalDate dataNascimento, String sexo) {
        this.id = id;
        this.clienteId = clienteId;
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.dataNascimento = dataNascimento;
        this.sexo = sexo;
    }

    public int getId() { return id; }
    public int getClienteId() { return clienteId; }
    public String getNome() { return nome; }
    public String getEspecie() { return especie; }
    public String getRaca() { return raca; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public String getSexo() { return sexo; }

    @Override
    public String toString() {
        return "ID: " + id + " | " + nome + " | " + especie + " | Raça: " + raca
                + " | Nascimento: " + dataNascimento + " | Sexo: " + sexo
                + " | Cliente ID: " + clienteId;
    }
}
