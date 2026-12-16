package com.example.projetofinal.model;

public class Ingrediente {
    private final long idIngrediente;
    private final String nome;
    private final String unidadeMedida; // kg, g, L, mL ou un
    private final double custoUnitario;

    public Ingrediente(long idIngrediente, String nome, String unidadeMedida,
                       double custoUnitario) {
        this.idIngrediente = idIngrediente;
        this.nome = nome;
        this.unidadeMedida = unidadeMedida;
        this.custoUnitario = custoUnitario;
    }

    public long getIdIngrediente() { return idIngrediente; }
    public String getNome() { return nome; }
    public String getUnidadeMedida() { return unidadeMedida; }
    public double getCustoUnitario() { return custoUnitario; }
}