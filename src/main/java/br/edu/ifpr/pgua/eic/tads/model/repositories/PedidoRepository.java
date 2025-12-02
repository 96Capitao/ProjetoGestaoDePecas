package br.edu.ifpr.pgua.eic.tads.model.repositories;

import java.util.List;

import com.github.hugoperlin.results.Resultado;
import br.edu.ifpr.pgua.eic.tads.model.Pedido;
import br.edu.ifpr.pgua.eic.tads.model.daos.PedidoDAO;

public class PedidoRepository {

    private PedidoDAO pedidoDAO;

    public PedidoRepository(PedidoDAO pedidoDAO) {
        this.pedidoDAO = pedidoDAO;
    }

    public Resultado<Pedido> salvar(Pedido p) {
        return pedidoDAO.salvar(p);
    }

    public Resultado<List<Pedido>> listarPorVenda(int idVenda) {
        return pedidoDAO.listarPorVenda(idVenda);
    }

    public Resultado<Boolean> deletar(int id) {
        return pedidoDAO.deletar(id);
    }
}
