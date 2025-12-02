package br.edu.ifpr.pgua.eic.tads.controllers;

import java.util.HashMap;
import java.util.Map;

import com.github.hugoperlin.results.Resultado;
import io.javalin.http.Context;
import br.edu.ifpr.pgua.eic.tads.model.Compatibilidade;
import br.edu.ifpr.pgua.eic.tads.model.daos.CompatibilidadeDAO;

public class CompatibilidadeController {

    private CompatibilidadeDAO compatDAO;

    public CompatibilidadeController(CompatibilidadeDAO compatDAO) {
        this.compatDAO = compatDAO;
    }

    public void listar(Context ctx) {
        Resultado<java.util.List<Compatibilidade>> res = compatDAO.listar();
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

    public void listarPorPeca(Context ctx) {
        int idPeca = Integer.parseInt(ctx.pathParam("idPeca"));
        Resultado<java.util.List<Compatibilidade>> res = compatDAO.listarPorPeca(idPeca);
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

    public void listarPorVeiculo(Context ctx) {
        int idVeiculo = Integer.parseInt(ctx.pathParam("idVeiculo"));
        Resultado<java.util.List<Compatibilidade>> res = compatDAO.listarPorVeiculo(idVeiculo);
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

    public void salvar(Context ctx) {
        try {
            Compatibilidade c = ctx.bodyAsClass(Compatibilidade.class);
            Resultado<Compatibilidade> res = compatDAO.salvar(c);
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

    public void deletar(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Resultado<Boolean> res = compatDAO.deletar(id);
            if (res.foiSucesso()) {
                Map<String, String> ok = new HashMap<>();
                ok.put("mensagem", "Compatibilidade deletada");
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
