package com.example.projetofinal.model;

public class Corte {
    private final long idcorte;
    private final String nome;

    public Corte (long idcorte, String nome) {
        this.idcorte = idcorte;
        this.nome = nome;
    }

    public long getidcorte(){return idcorte;}
    public String getnome(){return nome;}
}
