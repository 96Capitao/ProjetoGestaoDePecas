package br.edu.ifpr.pgua.eic.tads.controllers;

import java.util.HashMap;
import java.util.Map;
import java.util.List;

import com.github.hugoperlin.results.Resultado;
import io.javalin.http.Context;
import br.edu.ifpr.pgua.eic.tads.model.Venda;
import br.edu.ifpr.pgua.eic.tads.model.Pedido;
import br.edu.ifpr.pgua.eic.tads.model.daos.VendaDAO;
import br.edu.ifpr.pgua.eic.tads.model.daos.PedidoDAO;
import br.edu.ifpr.pgua.eic.tads.model.daos.PecasDAO;
import br.edu.ifpr.pgua.eic.tads.model.repositories.VendaRepository;

public class VendaController {

    private VendaDAO vendaDAO;
    private PedidoDAO pedidoDAO;
    private PecasDAO pecasDAO;
    private VendaRepository vendaRepository;

    public VendaController(VendaDAO vendaDAO, PedidoDAO pedidoDAO, PecasDAO pecasDAO) {
        this.vendaDAO = vendaDAO;
        this.pedidoDAO = pedidoDAO;
        this.pecasDAO = pecasDAO;
        this.vendaRepository = new VendaRepository(vendaDAO, pedidoDAO, pecasDAO);
    }

    public void listar(Context ctx) {
        Resultado<List<Venda>> res = vendaDAO.listar();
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
        Resultado<Venda> res = vendaDAO.buscarPorId(id);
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

    public void realizarVenda(Context ctx) {
        try {
            Map<String, Object> body = ctx.bodyAsClass(Map.class);

            Map<String, Object> vendaMap = (Map<String, Object>) body.get("venda");
            List<Map<String, Object>> pedidosList = (List<Map<String, Object>>) body.get("pedidos");

            Venda venda = mapearVenda(vendaMap);

            List<Pedido> pedidos = mapearPedidos(pedidosList);

            Resultado<Venda> res = vendaRepository.realizarVenda(venda, pedidos);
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
            Resultado<Boolean> res = vendaDAO.deletar(id);
            if (res.foiSucesso()) {
                Map<String, String> ok = new HashMap<>();
                ok.put("mensagem", "Venda deletada");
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

    private Venda mapearVenda(Map<String, Object> map) {
        int idCliente = ((Number) map.get("idCliente")).intValue();
        java.time.LocalDateTime dataVenda = java.time.LocalDateTime.parse((String) map.get("dataVenda"));
        java.math.BigDecimal valorTotal = new java.math.BigDecimal(map.get("valorTotal").toString());
        return new Venda(idCliente, dataVenda, valorTotal);
    }

    private List<Pedido> mapearPedidos(List<Map<String, Object>> lista) {
        List<Pedido> pedidos = new java.util.ArrayList<>();
        for (Map<String, Object> p : lista) {
            int idPecas = ((Number) p.get("idPecas")).intValue();
            int quantidade = ((Number) p.get("quantidadePedido")).intValue();
            java.math.BigDecimal preco = new java.math.BigDecimal(p.get("precoUnitario").toString());
            pedidos.add(new Pedido(0, idPecas, quantidade, preco));
        }
        return pedidos;
    }
}
