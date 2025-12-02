package br.edu.ifpr.pgua.eic.tads.controllers;

import java.util.HashMap;
import java.util.Map;

import com.github.hugoperlin.results.Resultado;
import io.javalin.http.Context;
import br.edu.ifpr.pgua.eic.tads.model.Veiculo;
import br.edu.ifpr.pgua.eic.tads.model.daos.VeiculoDAO;

public class VeiculoController {

    private VeiculoDAO veiculoDAO;

    public VeiculoController(VeiculoDAO veiculoDAO) {
        this.veiculoDAO = veiculoDAO;
    }

    public void listar(Context ctx) {
        Resultado<java.util.List<Veiculo>> res = veiculoDAO.listar();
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

    public void buscarPorId(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        Resultado<Veiculo> res = veiculoDAO.buscarPorId(id);
        if (res.foiSucesso()) {
            ctx.json(res.comoSucesso().getObj());
            ctx.status(200);
        } else {
            Map<String, String> erro = new HashMap<>();
            erro.put("erro", res.getMsg());
            ctx.json(erro);
            ctx.status(404);
        }
    }

    public void salvar(Context ctx) {
        try {
            Veiculo v = ctx.bodyAsClass(Veiculo.class);
            Resultado<Veiculo> res = veiculoDAO.salvar(v);
            if (res.foiSucesso()) {
                ctx.json(res.comoSucesso().getObj());
                ctx.status(201);
            } else {
                Map<String, String> erro = new HashMap<>();
                erro.put("erro", res.getMsg());
                ctx.json(erro);
                ctx.status(400);
            }
        } catch (Exception e) {
            Map<String, String> erro = new HashMap<>();
            erro.put("erro", "Erro ao processar requisição: " + e.getMessage());
            ctx.json(erro);
            ctx.status(400);
        }
    }

    public void atualizar(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Veiculo v = ctx.bodyAsClass(Veiculo.class);
            v.setIdVeiculo(id);
            Resultado<Boolean> res = veiculoDAO.atualizar(v);
            if (res.foiSucesso()) {
                Map<String, String> ok = new HashMap<>();
                ok.put("mensagem", "Veículo atualizado");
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

    public void deletar(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Resultado<Boolean> res = veiculoDAO.deletar(id);
            if (res.foiSucesso()) {
                Map<String, String> ok = new HashMap<>();
                ok.put("mensagem", "Veículo deletado");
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
