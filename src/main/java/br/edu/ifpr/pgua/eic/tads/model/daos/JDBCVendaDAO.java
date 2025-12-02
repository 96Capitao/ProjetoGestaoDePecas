package br.edu.ifpr.pgua.eic.tads.model.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

import com.github.hugoperlin.results.Resultado;
import br.edu.ifpr.pgua.eic.tads.model.Venda;
import br.edu.ifpr.pgua.eic.tads.model.FabricaConexoes;

public class JDBCVendaDAO implements VendaDAO {

    private FabricaConexoes fabrica;

    public JDBCVendaDAO(FabricaConexoes fabrica) {
        this.fabrica = fabrica;
    }

    private Venda mapearVenda(ResultSet rs) throws SQLException {
        int id = rs.getInt("ID_Venda");
        int idCliente = rs.getInt("ID_Cliente");
        Timestamp ts = rs.getTimestamp("Data_Venda");
        LocalDateTime data = ts.toLocalDateTime();
        BigDecimal total = rs.getBigDecimal("Valor_Total");
        return new Venda(id, idCliente, data, total);
    }

    @Override
    public Resultado<Venda> salvar(Venda venda) {
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "INSERT INTO Venda (ID_Cliente, Data_Venda, Valor_Total) VALUES (?,?,?)";
            PreparedStatement pstm = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstm.setInt(1, venda.getIdCliente());
            pstm.setTimestamp(2, Timestamp.valueOf(venda.getDataVenda()));
            pstm.setBigDecimal(3, venda.getValorTotal());

            int rows = pstm.executeUpdate();
            if (rows == 1) {
                try (ResultSet rs = pstm.getGeneratedKeys()) {
                    if (rs.next()) {
                        venda.setIdVenda(rs.getInt(1));
                    }
                }
                return Resultado.sucesso("Venda registrada", venda);
            }
            return Resultado.erro("Erro ao registrar venda");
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
    public Resultado<List<Venda>> listar() {
        List<Venda> lista = new ArrayList<>();
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "SELECT * FROM Venda ORDER BY Data_Venda DESC";
            PreparedStatement pstm = con.prepareStatement(sql);
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                lista.add(mapearVenda(rs));
            }
            return Resultado.sucesso("Lista de vendas", lista);
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao listar vendas: " + e.getMessage());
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
    public Resultado<Venda> buscarPorId(int id) {
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "SELECT * FROM Venda WHERE ID_Venda = ?";
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1, id);
            ResultSet rs = pstm.executeQuery();
            if (rs.next()) {
                return Resultado.sucesso("Venda encontrada", mapearVenda(rs));
            }
            return Resultado.erro("Venda não encontrada");
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao buscar venda: " + e.getMessage());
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
            String sql = "DELETE FROM Venda WHERE ID_Venda = ?";
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1, id);
            int rows = pstm.executeUpdate();
            if (rows == 1) {
                return Resultado.sucesso("Venda removida", true);
            }
            return Resultado.erro("Venda não encontrada");
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao deletar venda: " + e.getMessage());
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
