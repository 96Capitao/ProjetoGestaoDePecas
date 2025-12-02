package br.edu.ifpr.pgua.eic.tads.model;

import java.math.BigDecimal;

public class Pedido {
    private int idPedido;
    private int idVenda;
    private int idPecas;
    private int quantidadePedido;
    private BigDecimal precoUnitario;

    public Pedido(int idVenda, int idPecas, int quantidadePedido, BigDecimal precoUnitario) {
        this.idVenda = idVenda;
        this.idPecas = idPecas;
        this.quantidadePedido = quantidadePedido;
        this.precoUnitario = precoUnitario;
    }

    public Pedido(int idPedido, int idVenda, int idPecas, int quantidadePedido, BigDecimal precoUnitario) {
        this(idVenda, idPecas, quantidadePedido, precoUnitario);
        this.idPedido = idPedido;
    }

    // Getters
    public int getIdPedido() {
        return idPedido;
    }

    public int getIdVenda() {
        return idVenda;
    }

    public int getIdPecas() {
        return idPecas;
    }

    public int getQuantidadePedido() {
        return quantidadePedido;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    // Setters
    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public void setIdVenda(int idVenda) {
        this.idVenda = idVenda;
    }

    public void setIdPecas(int idPecas) {
        this.idPecas = idPecas;
    }

    public void setQuantidadePedido(int quantidadePedido) {
        this.quantidadePedido = quantidadePedido;
    }

    public void setPrecoUnitario(BigDecimal precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    // Calcula subtotal do pedido
    public BigDecimal getSubtotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidadePedido));
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "idPedido=" + idPedido +
                ", idVenda=" + idVenda +
                ", idPecas=" + idPecas +
                ", quantidadePedido=" + quantidadePedido +
                ", precoUnitario=" + precoUnitario +
                '}';
    }
}
