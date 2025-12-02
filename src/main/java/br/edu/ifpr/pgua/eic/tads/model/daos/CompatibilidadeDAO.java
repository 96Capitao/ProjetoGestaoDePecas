package br.edu.ifpr.pgua.eic.tads.model.daos;

import java.util.List;
import com.github.hugoperlin.results.Resultado;
import br.edu.ifpr.pgua.eic.tads.model.Compatibilidade;

public interface CompatibilidadeDAO {
    Resultado<Compatibilidade> salvar(Compatibilidade c);

    Resultado<List<Compatibilidade>> listar();

    Resultado<List<Compatibilidade>> listarPorPeca(int idPeca);

    Resultado<List<Compatibilidade>> listarPorVeiculo(int idVeiculo);

    Resultado<Boolean> deletar(int id);
}
