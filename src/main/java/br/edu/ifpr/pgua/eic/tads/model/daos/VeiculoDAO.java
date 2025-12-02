package br.edu.ifpr.pgua.eic.tads.model.daos;

import java.util.List;
import com.github.hugoperlin.results.Resultado;
import br.edu.ifpr.pgua.eic.tads.model.Veiculo;

public interface VeiculoDAO {
    Resultado<Veiculo> salvar(Veiculo veiculo);

    Resultado<List<Veiculo>> listar();

    Resultado<Veiculo> buscarPorId(int id);

    Resultado<Boolean> atualizar(Veiculo veiculo);

    Resultado<Boolean> deletar(int id);
}
