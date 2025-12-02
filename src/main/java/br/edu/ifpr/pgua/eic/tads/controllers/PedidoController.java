package br.edu.ifpr.pgua.eic.tads.controllers;

import java.util.HashMap;
import java.util.Map;
import java.util.List;

import com.github.hugoperlin.results.Resultado;
import io.javalin.http.Context;
import br.edu.ifpr.pgua.eic.tads.model.Pedido;
import br.edu.ifpr.pgua.eic.tads.model.daos.PedidoDAO;
import br.edu.ifpr.pgua.eic.tads.model.repositories.PedidoRepository;

public class PedidoController {

    private PedidoDAO pedidoDAO;
    private PedidoRepository pedidoRepository;

    public PedidoController(PedidoDAO pedidoDAO) {
        this.pedidoDAO = pedidoDAO;
        this.pedidoRepository = new PedidoRepository(pedidoDAO);
    }

    public void listarPorVenda(Context ctx) {
        int idVenda = Integer.parseInt(ctx.pathParam("idVenda"));
        Resultado<List<Pedido>> res = pedidoDAO.listarPorVenda(idVenda);
        if (res.foiSucesso()) {
            ctx.json(res.comoSucesso().getObj());
            ctx.status(200);
        } else {
            Map<String, String> erro = new HashMap<>();
            erro.put("erro", res.getMsg());
            ctx.json(erro);
            ctx.status(400);
        }
    }

    public void deletar(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Resultado<Boolean> res = pedidoDAO.deletar(id);
            if (res.foiSucesso()) {
                Map<String, String> ok = new HashMap<>();
                ok.put("mensagem", "Pedido deletado");
                ctx.json(ok);
                ctx.status(200);
            } else {
                Map<String, String> erro = new HashMap<>();
                erro.put("erro", res.getMsg());
                ctx.json(erro);
                ctx.status(404);
            }
        } catch (Exception e) {
            Map<String, String> erro = new HashMap<>();
            erro.put("erro", "Erro ao processar requisição: " + e.getMessage());
            ctx.json(erro);
            ctx.status(400);
        }
    }
}
