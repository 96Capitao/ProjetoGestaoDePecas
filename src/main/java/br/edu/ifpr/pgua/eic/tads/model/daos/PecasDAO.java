package br.edu.ifpr.pgua.eic.tads.model.daos;

import java.util.List;
import com.github.hugoperlin.results.Resultado;
import br.edu.ifpr.pgua.eic.tads.model.Peca;

public interface PecasDAO {
    Resultado<Peca> salvar(Peca peca);

    Resultado<List<Peca>> listar();

    Resultado<Peca> buscarPorId(int id);

    Resultado<Boolean> atualizar(Peca peca);

    Resultado<Boolean> deletar(int id);

    Resultado<List<Peca>> buscarPorVeiculo(int idVeiculo);
}
