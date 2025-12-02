package br.edu.ifpr.pgua.eic.tads;

import br.edu.ifpr.pgua.eic.tads.model.FabricaConexoes;
import br.edu.ifpr.pgua.eic.tads.utils.JavalinUtils;
import br.edu.ifpr.pgua.eic.tads.model.daos.*;
import br.edu.ifpr.pgua.eic.tads.controllers.*;

public class App {

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("  SISTEMA DE GESTÃO DE PEÇAS AUTOMOTIVAS");
        System.out.println("  Versão 1.0 - Projeto Acadêmico");
        System.out.println("==============================================\n");

        // Inicializar banco de dados
        System.out.println(">>> Inicializando banco de dados...");
        FabricaConexoes fabrica = FabricaConexoes.getInstance();
        fabrica.verificarOuCriarTabelas();
        System.out.println(">>> Banco de dados pronto!\n");

        // Inicializar servidor web
        System.out.println(">>> Iniciando servidor Javalin na porta 7070...");
        var app = JavalinUtils.makeApp(7070);

        // Instanciar DAOs
        VeiculoDAO veiculoDAO = new JDBCVeiculoDAO(fabrica);
        CompatibilidadeDAO compatDAO = new JDBCCompatibilidadeDAO(fabrica);
        VendaDAO vendaDAO = new JDBCVendaDAO(fabrica);
        PedidoDAO pedidoDAO = new JDBCPedidoDAO(fabrica);
        PecasDAO pecasDAO = new JDBCPecasDAO(fabrica);

        // Instanciar Controllers
        VeiculoController veiculoCtrl = new VeiculoController(veiculoDAO);
        CompatibilidadeController compatCtrl = new CompatibilidadeController(compatDAO);
        VendaController vendaCtrl = new VendaController(vendaDAO, pedidoDAO, pecasDAO);
        PedidoController pedidoCtrl = new PedidoController(pedidoDAO);

        System.out.println(">>> Servidor iniciado com sucesso!");
        System.out.println(">>> Acesse: http://localhost:7070");
        System.out.println("==============================================\n");

        // Registrar rotas
        app.get("/", ctx -> ctx.json(new java.util.HashMap<String, String>() {
            {
                put("mensagem", "Sistema de Gestão de Peças Automotivas");
                put("versao", "1.0");
                put("status", "online");
            }
        }));

        // Health check
        app.get("/health", ctx -> ctx.json(new java.util.HashMap<String, Object>() {
            {
                put("status", "ok");
                put("timestamp", java.time.LocalDateTime.now());
            }
        }));

        // Rotas de Veículos
        app.get("/api/veiculos", veiculoCtrl::listar);
        app.get("/api/veiculos/{id}", veiculoCtrl::buscarPorId);
        app.post("/api/veiculos", veiculoCtrl::salvar);
        app.put("/api/veiculos/{id}", veiculoCtrl::atualizar);
        app.delete("/api/veiculos/{id}", veiculoCtrl::deletar);

        // Rotas de Compatibilidade
        app.get("/api/compatibilidades", compatCtrl::listar);
        app.get("/api/compatibilidades/peca/{idPeca}", compatCtrl::listarPorPeca);
        app.get("/api/compatibilidades/veiculo/{idVeiculo}", compatCtrl::listarPorVeiculo);
        app.post("/api/compatibilidades", compatCtrl::salvar);
        app.delete("/api/compatibilidades/{id}", compatCtrl::deletar);

        // Rotas de Vendas
        app.get("/api/vendas", vendaCtrl::listar);
        app.get("/api/vendas/{id}", vendaCtrl::buscarPorId);
        app.post("/api/vendas", vendaCtrl::realizarVenda);
        app.delete("/api/vendas/{id}", vendaCtrl::deletar);

        // Rotas de Pedidos
        app.get("/api/vendas/{idVenda}/pedidos", pedidoCtrl::listarPorVenda);
        app.delete("/api/pedidos/{id}", pedidoCtrl::deletar);
    }
}
