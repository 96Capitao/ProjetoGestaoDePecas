package br.edu.ifpr.pgua.eic.tads.model.repositories;

import java.util.ArrayList;
import java.util.List;

import com.github.hugoperlin.results.Resultado;
import br.edu.ifpr.pgua.eic.tads.model.Venda;
import br.edu.ifpr.pgua.eic.tads.model.Pedido;
import br.edu.ifpr.pgua.eic.tads.model.Peca;
import br.edu.ifpr.pgua.eic.tads.model.daos.VendaDAO;
import br.edu.ifpr.pgua.eic.tads.model.daos.PedidoDAO;
import br.edu.ifpr.pgua.eic.tads.model.daos.PecasDAO;

public class VendaRepository {

    private VendaDAO vendaDAO;
    private PedidoDAO pedidoDAO;
    private PecasDAO pecasDAO;

    public VendaRepository(VendaDAO vendaDAO, PedidoDAO pedidoDAO, PecasDAO pecasDAO) {
        this.vendaDAO = vendaDAO;
        this.pedidoDAO = pedidoDAO;
        this.pecasDAO = pecasDAO;
    }

    
    public Resultado<Venda> realizarVenda(Venda venda, List<Pedido> pedidos) {
        
        Resultado<Venda> rVenda = vendaDAO.salvar(venda);
        if (!rVenda.foiSucesso()) {
            return Resultado.erro(rVenda.getMsg());
        }
        Venda vendaCriada = rVenda.comoSucesso().getObj();

        List<Pedido> pedidosGravados = new ArrayList<>();
        List<Peca> pecasOriginais = new ArrayList<>();

        try {
            for (Pedido p : pedidos) {
                Resultado<Peca> rPeca = pecasDAO.buscarPorId(p.getIdPecas());
                if (!rPeca.foiSucesso()) {
                    throw new RuntimeException("Peça não encontrada: " + p.getIdPecas());
                }
                Peca peca = rPeca.comoSucesso().getObj();

                if (peca.getQuantidade() < p.getQuantidadePedido()) {
                    throw new RuntimeException("Estoque insuficiente para peça id=" + p.getIdPecas());
                }

                Peca copia = new Peca(peca.getIdPecas(), peca.getNome(), peca.getDescricao(), peca.getPrecoVenda(),
                        peca.getPrecoCompra(), peca.getLocalizacao(), peca.getQuantidade(), peca.getIdLoja());
                pecasOriginais.add(copia);

                peca.setQuantidade(peca.getQuantidade() - p.getQuantidadePedido());
                Resultado<Boolean> rAtualiza = pecasDAO.atualizar(peca);
                if (!rAtualiza.foiSucesso()) {
                    throw new RuntimeException("Falha ao atualizar estoque da peça id=" + p.getIdPecas());
                }

                p.setIdVenda(vendaCriada.getIdVenda());
                Resultado<Pedido> rPedido = pedidoDAO.salvar(p);
                if (!rPedido.foiSucesso()) {
                    throw new RuntimeException("Falha ao gravar pedido para peça id=" + p.getIdPecas());
                }
                pedidosGravados.add(rPedido.comoSucesso().getObj());
            }

            return Resultado.sucesso("Venda realizada com sucesso", vendaCriada);
        } catch (RuntimeException ex) {
            String erro = ex.getMessage();
            for (Pedido pg : pedidosGravados) {
                try {
                    pedidoDAO.deletar(pg.getIdPedido());
                } catch (Exception e) {
                }
            }
            for (Peca pOrig : pecasOriginais) {
                try {
                    pecasDAO.atualizar(pOrig);
                } catch (Exception e) {
                }
            }
            try {
                vendaDAO.deletar(vendaCriada.getIdVenda());
            } catch (Exception e) {
            }
            return Resultado.erro("Erro ao realizar venda: " + erro);
        }
    }
}
