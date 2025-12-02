package br.edu.ifpr.pgua.eic.tads.model;

public class Compatibilidade {
    private int idCompatibilidade;
    private int idPecas;
    private int idVeiculo;
    private String observacao;

    public Compatibilidade(int idPecas, int idVeiculo, String observacao) {
        this.idPecas = idPecas;
        this.idVeiculo = idVeiculo;
        this.observacao = observacao;
    }

    public Compatibilidade(int idCompatibilidade, int idPecas, int idVeiculo, String observacao) {
        this(idPecas, idVeiculo, observacao);
        this.idCompatibilidade = idCompatibilidade;
    }

    
    public int getIdCompatibilidade() {
        return idCompatibilidade;
    }

    public int getIdPecas() {
        return idPecas;
    }

    public int getIdVeiculo() {
        return idVeiculo;
    }

    public String getObservacao() {
        return observacao;
    }

    
    public void setIdCompatibilidade(int idCompatibilidade) {
        this.idCompatibilidade = idCompatibilidade;
    }

    public void setIdPecas(int idPecas) {
        this.idPecas = idPecas;
    }

    public void setIdVeiculo(int idVeiculo) {
        this.idVeiculo = idVeiculo;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    @Override
    public String toString() {
        return "Compatibilidade{" +
                "idCompatibilidade=" + idCompatibilidade +
                ", idPecas=" + idPecas +
                ", idVeiculo=" + idVeiculo +
                ", observacao='" + observacao + '\'' +
                '}';
    }
}
