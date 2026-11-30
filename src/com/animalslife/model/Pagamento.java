package com.animalslife.model;

import java.time.LocalDate;

public class Pagamento {
    private final int id;
    private final int consultaId;
    private double valor;
    private LocalDate dataPagamento;
    private String formaPagamento;
    private String status;

    public Pagamento(int id, int consultaId, double valor, LocalDate dataPagamento,
                     String formaPagamento, String status) {
        this.id = id;
        this.consultaId = consultaId;
        this.valor = valor;
        this.dataPagamento = dataPagamento;
        this.formaPagamento = formaPagamento;
        this.status = status;
    }

    public int getId() { return id; }
    public int getConsultaId() { return consultaId; }
    public double getValor() { return valor; }
    public LocalDate getDataPagamento() { return dataPagamento; }
    public String getFormaPagamento() { return formaPagamento; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return String.format("Pagamento ID: %d | Consulta ID: %d | R$ %.2f | Data: %s | %s | %s",
                id, consultaId, valor, dataPagamento, formaPagamento, status);
    }
}
