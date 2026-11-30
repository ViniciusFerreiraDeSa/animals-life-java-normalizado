package com.animalslife.model;

import java.time.LocalDate;

public class Consulta {
    private final int id;
    private final int agendamentoId;
    private final LocalDate dataAtendimento;
    private String sintomas;
    private String diagnostico;
    private String tratamento;
    private String observacoes;

    public Consulta(int id, int agendamentoId, LocalDate dataAtendimento,
                    String sintomas, String diagnostico, String tratamento, String observacoes) {
        this.id = id;
        this.agendamentoId = agendamentoId;
        this.dataAtendimento = dataAtendimento;
        this.sintomas = sintomas;
        this.diagnostico = diagnostico;
        this.tratamento = tratamento;
        this.observacoes = observacoes;
    }

    public int getId() { return id; }
    public int getAgendamentoId() { return agendamentoId; }
    public LocalDate getDataAtendimento() { return dataAtendimento; }
    public String getSintomas() { return sintomas; }
    public String getDiagnostico() { return diagnostico; }
    public String getTratamento() { return tratamento; }
    public String getObservacoes() { return observacoes; }

    @Override
    public String toString() {
        return "Consulta ID: " + id + " | Agendamento ID: " + agendamentoId
                + " | Data: " + dataAtendimento + "\n  Sintomas: " + sintomas
                + "\n  Diagnóstico: " + diagnostico + "\n  Tratamento: " + tratamento
                + "\n  Observações: " + observacoes;
    }
}
