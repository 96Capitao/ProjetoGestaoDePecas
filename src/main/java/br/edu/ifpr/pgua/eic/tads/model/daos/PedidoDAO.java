package br.edu.ifpr.pgua.eic.tads.model.daos;

import java.util.List;
import com.github.hugoperlin.results.Resultado;
import br.edu.ifpr.pgua.eic.tads.model.Pedido;

public interface PedidoDAO {
    Resultado<Pedido> salvar(Pedido pedido);

    Resultado<List<Pedido>> listarPorVenda(int idVenda);

    Resultado<Boolean> deletar(int id);
}
