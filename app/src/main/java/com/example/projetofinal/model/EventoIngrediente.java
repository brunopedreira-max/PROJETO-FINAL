package com.example.projetofinal.model;

public class EventoIngrediente {
    private final long idEvento;
    private final long idIngrediente;
    private final double quantidade;

    public EventoIngrediente(long idEvento, long idIngrediente, double quantidade) {
        this.idEvento = idEvento;
        this.idIngrediente = idIngrediente;
        this.quantidade = quantidade;
    }

    public long getIdEvento() { return idEvento; }
    public long getIdIngrediente() { return idIngrediente; }
    public double getQuantidade() { return quantidade; }
}
