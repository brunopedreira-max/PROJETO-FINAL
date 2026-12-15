package com.example.projetofinal.model;

public class Agendamento {
    private final long idagendamento;
    private final long idcliente;
    private final long idcorte;
    private final String status;
    private final double preco;
    private final String dataCriacao;
    private final String dataAgendamento;

    public Agendamento(long idagendamento, long idcliente, long idcorte, String status,
                       double preco, String dataCriacao, String dataAgendamento) {
        this.idagendamento = idagendamento;
        this.idcliente = idcliente;
        this.idcorte = idcorte;
        this.status = status;
        this.preco = preco;
        this.dataCriacao = dataCriacao;
        this.dataAgendamento = dataAgendamento;
    }

    public long getidagendamento(){return idagendamento;}
    public long getidcliente(){return idcliente;}
    public long getidcorte(){return idcorte;}
    public String getstatus(){return status;}
    public double getpreco(){return preco;}
    public String getdataCriacao(){return dataCriacao;}
    public String getdataAgendamento(){return dataAgendamento;}
}
