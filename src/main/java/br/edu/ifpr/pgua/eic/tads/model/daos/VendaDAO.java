package br.edu.ifpr.pgua.eic.tads.model.daos;

import java.util.List;
import com.github.hugoperlin.results.Resultado;
import br.edu.ifpr.pgua.eic.tads.model.Venda;

public interface VendaDAO {
    Resultado<Venda> salvar(Venda venda);

    Resultado<List<Venda>> listar();

    Resultado<Venda> buscarPorId(int id);

    Resultado<Boolean> deletar(int id);
}
