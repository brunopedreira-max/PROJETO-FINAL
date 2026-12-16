package com.example.projetofinal.model;

public class Orcamento {
    private final long idOrcamento;
    private final long idEvento;
    private final double valorOrcado;

    public Orcamento(long idOrcamento, long idEvento, double valorOrcado) {
        this.idOrcamento = idOrcamento;
        this.idEvento = idEvento;
        this.valorOrcado = valorOrcado;
    }

    public long getIdOrcamento() { return idOrcamento; }
    public long getIdEvento() { return idEvento; }
    public double getValorOrcado() { return valorOrcado; }
}
