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
import br.edu.ifpr.pgua.eic.tads.model.Peca;
import br.edu.ifpr.pgua.eic.tads.model.FabricaConexoes;

public class JDBCPecasDAO implements PecasDAO {

    private FabricaConexoes fabrica;

    public JDBCPecasDAO(FabricaConexoes fabrica) {
        this.fabrica = fabrica;
    }

    private Peca mapearPeca(ResultSet rs) throws SQLException {
        int id = rs.getInt("ID_Pecas");
        String nome = rs.getString("Nome");
        String descricao = rs.getString("Descricao");
        BigDecimal precoVenda = rs.getBigDecimal("Preco_Venda");
        BigDecimal precoCompra = rs.getBigDecimal("Preco_Compra");
        String localizacao = rs.getString("Localizacao");
        int quantidade = rs.getInt("Quantidade");
        int idLoja = rs.getInt("ID_Loja");
        return new Peca(id, nome, descricao, precoVenda, precoCompra, localizacao, quantidade, idLoja);
    }

    @Override
    public Resultado<Peca> salvar(Peca peca) {
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "INSERT INTO Pecas (Nome, Descricao, Preco_Venda, Preco_Compra, Localizacao, Quantidade, ID_Loja) VALUES (?,?,?,?,?,?,?)";
            PreparedStatement pstm = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstm.setString(1, peca.getNome());
            pstm.setString(2, peca.getDescricao());
            pstm.setBigDecimal(3, peca.getPrecoVenda());
            pstm.setBigDecimal(4, peca.getPrecoCompra());
            pstm.setString(5, peca.getLocalizacao());
            pstm.setInt(6, peca.getQuantidade());
            pstm.setInt(7, peca.getIdLoja());

            int rows = pstm.executeUpdate();
            if (rows == 1) {
                try (ResultSet rs = pstm.getGeneratedKeys()) {
                    if (rs.next()) {
                        peca.setIdPecas(rs.getInt(1));
                    }
                }
                return Resultado.sucesso("Peça cadastrada com sucesso", peca);
            } else {
                return Resultado.erro("Não foi possível cadastrar a peça");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao acessar o banco: " + e.getMessage());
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
    public Resultado<List<Peca>> listar() {
        List<Peca> lista = new ArrayList<>();
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "SELECT * FROM Pecas ORDER BY Nome";
            PreparedStatement pstm = con.prepareStatement(sql);
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                lista.add(mapearPeca(rs));
            }
            return Resultado.sucesso("Lista obtida", lista);
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao listar peças: " + e.getMessage());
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
    public Resultado<Peca> buscarPorId(int id) {
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "SELECT * FROM Pecas WHERE ID_Pecas = ?";
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1, id);
            ResultSet rs = pstm.executeQuery();
            if (rs.next()) {
                return Resultado.sucesso("Peça encontrada", mapearPeca(rs));
            }
            return Resultado.erro("Peça não encontrada");
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao buscar peça: " + e.getMessage());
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
    public Resultado<Boolean> atualizar(Peca peca) {
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "UPDATE Pecas SET Nome=?, Descricao=?, Preco_Venda=?, Preco_Compra=?, Localizacao=?, Quantidade=?, ID_Loja=? WHERE ID_Pecas=?";
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setString(1, peca.getNome());
            pstm.setString(2, peca.getDescricao());
            pstm.setBigDecimal(3, peca.getPrecoVenda());
            pstm.setBigDecimal(4, peca.getPrecoCompra());
            pstm.setString(5, peca.getLocalizacao());
            pstm.setInt(6, peca.getQuantidade());
            pstm.setInt(7, peca.getIdLoja());
            pstm.setInt(8, peca.getIdPecas());

            int rows = pstm.executeUpdate();
            if (rows == 1) {
                return Resultado.sucesso("Peça atualizada", true);
            }
            return Resultado.erro("Peça não encontrada");
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao atualizar peça: " + e.getMessage());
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
            String sql = "DELETE FROM Pecas WHERE ID_Pecas = ?";
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1, id);
            int rows = pstm.executeUpdate();
            if (rows == 1) {
                return Resultado.sucesso("Peça removida", true);
            }
            return Resultado.erro("Peça não encontrada");
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao deletar peça: " + e.getMessage());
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
    public Resultado<List<Peca>> buscarPorVeiculo(int idVeiculo) {
        List<Peca> lista = new ArrayList<>();
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "SELECT p.* FROM Pecas p JOIN Compatibilidade c ON p.ID_Pecas = c.ID_Pecas WHERE c.ID_Veiculo = ? ORDER BY p.Nome";
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1, idVeiculo);
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                lista.add(mapearPeca(rs));
            }
            return Resultado.sucesso("Peças compatíveis", lista);
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao buscar compatibilidades: " + e.getMessage());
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
