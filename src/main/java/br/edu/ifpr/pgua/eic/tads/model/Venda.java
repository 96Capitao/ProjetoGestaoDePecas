package br.edu.ifpr.pgua.eic.tads.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Venda {
    private int idVenda;
    private int idCliente;
    private LocalDateTime dataVenda;
    private BigDecimal valorTotal;

    public Venda(int idCliente, LocalDateTime dataVenda, BigDecimal valorTotal) {
        this.idCliente = idCliente;
        this.dataVenda = dataVenda;
        this.valorTotal = valorTotal;
    }

    public Venda(int idVenda, int idCliente, LocalDateTime dataVenda, BigDecimal valorTotal) {
        this(idCliente, dataVenda, valorTotal);
        this.idVenda = idVenda;
    }

    // Getters
    public int getIdVenda() {
        return idVenda;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public LocalDateTime getDataVenda() {
        return dataVenda;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    // Setters
    public void setIdVenda(int idVenda) {
        this.idVenda = idVenda;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public void setDataVenda(LocalDateTime dataVenda) {
        this.dataVenda = dataVenda;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    @Override
    public String toString() {
        return "Venda{" +
                "idVenda=" + idVenda +
                ", idCliente=" + idCliente +
                ", dataVenda=" + dataVenda +
                ", valorTotal=" + valorTotal +
                '}';
    }
}
