package com.example.projetofinal.model;

public class Cliente {
    private final long idcliente;
    private final String nome;
    private final String telefone;

    public Cliente(long idcliente, String nome, String telefone) {
        this.idcliente = idcliente;
        this.nome = nome;
        this.telefone = telefone;
    }

    public long getidcliente(){ return idcliente;}
    public String getnome(){return nome;}
    public String gettelefone(){return telefone;}
}
