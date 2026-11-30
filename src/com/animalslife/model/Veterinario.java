package com.animalslife.model;

public class Veterinario {
    private final int id;
    private String nome;
    private String crmv;
    private String especialidade;
    private String telefone;

    public Veterinario(int id, String nome, String crmv, String especialidade, String telefone) {
        this.id = id;
        this.nome = nome;
        this.crmv = crmv;
        this.especialidade = especialidade;
        this.telefone = telefone;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCrmv() { return crmv; }
    public String getEspecialidade() { return especialidade; }
    public String getTelefone() { return telefone; }

    @Override
    public String toString() {
        return "ID: " + id + " | " + nome + " | CRMV: " + crmv
                + " | Especialidade: " + especialidade + " | Telefone: " + telefone;
    }
}
