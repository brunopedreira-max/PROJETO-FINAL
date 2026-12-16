package com.example.projetofinal.model;

public class Evento {
    private final long idEvento;
    private final String nomeEvento;
    private final String localEvento;
    private final String dataEvento;

    public Evento(long idEvento, String nomeEvento, String localEvento, String dataEvento) {
        this.idEvento = idEvento;
        this.nomeEvento = nomeEvento;
        this.localEvento = localEvento;
        this.dataEvento = dataEvento;
    }

    public long getIdEvento() { return idEvento; }
    public String getNomeEvento() { return nomeEvento; }
    public String getLocalEvento() { return localEvento; }
    public String getDataEvento() { return dataEvento; }
}
