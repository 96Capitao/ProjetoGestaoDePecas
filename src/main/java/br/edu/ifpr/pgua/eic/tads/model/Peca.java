package br.edu.ifpr.pgua.eic.tads.model;

import java.math.BigDecimal;

public class Peca {
    private int idPecas;
    private String nome;
    private String descricao;
    private BigDecimal precoVenda;
    private BigDecimal precoCompra;
    private String localizacao;
    private int quantidade;
    private int idLoja;

    public Peca(String nome, String descricao, BigDecimal precoVenda, BigDecimal precoCompra, String localizacao,
            int quantidade, int idLoja) {
        this.nome = nome;
        this.descricao = descricao;
        this.precoVenda = precoVenda;
        this.precoCompra = precoCompra;
        this.localizacao = localizacao;
        this.quantidade = quantidade;
        this.idLoja = idLoja;
    }

    public Peca(int idPecas, String nome, String descricao, BigDecimal precoVenda, BigDecimal precoCompra,
            String localizacao, int quantidade, int idLoja) {
        this(nome, descricao, precoVenda, precoCompra, localizacao, quantidade, idLoja);
        this.idPecas = idPecas;
    }

    // Getters
    public int getIdPecas() {
        return idPecas;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getPrecoVenda() {
        return precoVenda;
    }

    public BigDecimal getPrecoCompra() {
        return precoCompra;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public int getIdLoja() {
        return idLoja;
    }

    // Setters
    public void setIdPecas(int idPecas) {
        this.idPecas = idPecas;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPrecoVenda(BigDecimal precoVenda) {
        this.precoVenda = precoVenda;
    }

    public void setPrecoCompra(BigDecimal precoCompra) {
        this.precoCompra = precoCompra;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void setIdLoja(int idLoja) {
        this.idLoja = idLoja;
    }

    @Override
    public String toString() {
        return "Peca{" +
                "idPecas=" + idPecas +
                ", nome='" + nome + '\'' +
                ", precoVenda=" + precoVenda +
                ", quantidade=" + quantidade +
                ", idLoja=" + idLoja +
                '}';
    }
}
