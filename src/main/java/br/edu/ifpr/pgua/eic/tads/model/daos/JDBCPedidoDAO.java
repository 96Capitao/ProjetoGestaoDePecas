package br.edu.ifpr.pgua.eic.tads.model.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

import com.github.hugoperlin.results.Resultado;
import br.edu.ifpr.pgua.eic.tads.model.Pedido;
import br.edu.ifpr.pgua.eic.tads.model.FabricaConexoes;

public class JDBCPedidoDAO implements PedidoDAO {

    private FabricaConexoes fabrica;

    public JDBCPedidoDAO(FabricaConexoes fabrica) {
        this.fabrica = fabrica;
    }

    private Pedido mapear(ResultSet rs) throws SQLException {
        int id = rs.getInt("ID_Pedido");
        int idVenda = rs.getInt("ID_Venda");
        int idPecas = rs.getInt("ID_Pecas");
        int quantidade = rs.getInt("Quantidade_Pedido");
        BigDecimal preco = rs.getBigDecimal("Preco_Unitario");
        return new Pedido(id, idVenda, idPecas, quantidade, preco);
    }

    @Override
    public Resultado<Pedido> salvar(Pedido pedido) {
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "INSERT INTO Pedido (ID_Venda, ID_Pecas, Quantidade_Pedido, Preco_Unitario) VALUES (?,?,?,?)";
            PreparedStatement pstm = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstm.setInt(1, pedido.getIdVenda());
            pstm.setInt(2, pedido.getIdPecas());
            pstm.setInt(3, pedido.getQuantidadePedido());
            pstm.setBigDecimal(4, pedido.getPrecoUnitario());

            int rows = pstm.executeUpdate();
            if (rows == 1) {
                try (ResultSet rs = pstm.getGeneratedKeys()) {
                    if (rs.next()) {
                        pedido.setIdPedido(rs.getInt(1));
                    }
                }
                return Resultado.sucesso("Pedido registrado", pedido);
            }
            return Resultado.erro("Erro ao registrar pedido");
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao acessar banco: " + e.getMessage());
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public Resultado<List<Pedido>> listarPorVenda(int idVenda) {
        List<Pedido> lista = new ArrayList<>();
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "SELECT * FROM Pedido WHERE ID_Venda = ? ORDER BY ID_Pedido";
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1, idVenda);
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                lista.add(mapear(rs));
            }
            return Resultado.sucesso("Pedidos da venda", lista);
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao listar pedidos: " + e.getMessage());
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public Resultado<Boolean> deletar(int id) {
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "DELETE FROM Pedido WHERE ID_Pedido = ?";
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1, id);
            int rows = pstm.executeUpdate();
            if (rows == 1) {
                return Resultado.sucesso("Pedido removido", true);
            }
            return Resultado.erro("Pedido não encontrado");
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao deletar pedido: " + e.getMessage());
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
