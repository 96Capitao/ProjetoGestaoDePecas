package br.edu.ifpr.pgua.eic.tads.model.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.github.hugoperlin.results.Resultado;
import br.edu.ifpr.pgua.eic.tads.model.Compatibilidade;
import br.edu.ifpr.pgua.eic.tads.model.FabricaConexoes;

public class JDBCCompatibilidadeDAO implements CompatibilidadeDAO {

    private FabricaConexoes fabrica;

    public JDBCCompatibilidadeDAO(FabricaConexoes fabrica) {
        this.fabrica = fabrica;
    }

    private Compatibilidade mapear(ResultSet rs) throws SQLException {
        int id = rs.getInt("ID_Compatibilidade");
        int idPecas = rs.getInt("ID_Pecas");
        int idVeiculo = rs.getInt("ID_Veiculo");
        String obs = rs.getString("Observacao");
        return new Compatibilidade(id, idPecas, idVeiculo, obs);
    }

    @Override
    public Resultado<Compatibilidade> salvar(Compatibilidade c) {
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "INSERT INTO Compatibilidade (ID_Pecas, ID_Veiculo, Observacao) VALUES (?,?,?)";
            PreparedStatement pstm = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstm.setInt(1, c.getIdPecas());
            pstm.setInt(2, c.getIdVeiculo());
            pstm.setString(3, c.getObservacao());

            int rows = pstm.executeUpdate();
            if (rows == 1) {
                try (ResultSet rs = pstm.getGeneratedKeys()) {
                    if (rs.next()) {
                        c.setIdCompatibilidade(rs.getInt(1));
                    }
                }
                return Resultado.sucesso("Compatibilidade cadastrada", c);
            }
            return Resultado.erro("Não foi possível cadastrar compatibilidade");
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
    public Resultado<List<Compatibilidade>> listar() {
        List<Compatibilidade> lista = new ArrayList<>();
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "SELECT * FROM Compatibilidade ORDER BY ID_Compatibilidade";
            PreparedStatement pstm = con.prepareStatement(sql);
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                lista.add(mapear(rs));
            }
            return Resultado.sucesso("Lista de compatibilidades", lista);
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao listar compatibilidades: " + e.getMessage());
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
    public Resultado<List<Compatibilidade>> listarPorPeca(int idPeca) {
        List<Compatibilidade> lista = new ArrayList<>();
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "SELECT * FROM Compatibilidade WHERE ID_Pecas = ? ORDER BY ID_Compatibilidade";
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1, idPeca);
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                lista.add(mapear(rs));
            }
            return Resultado.sucesso("Compatibilidades por peça", lista);
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao listar compatibilidades: " + e.getMessage());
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
    public Resultado<List<Compatibilidade>> listarPorVeiculo(int idVeiculo) {
        List<Compatibilidade> lista = new ArrayList<>();
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "SELECT * FROM Compatibilidade WHERE ID_Veiculo = ? ORDER BY ID_Compatibilidade";
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1, idVeiculo);
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                lista.add(mapear(rs));
            }
            return Resultado.sucesso("Compatibilidades por veículo", lista);
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao listar compatibilidades: " + e.getMessage());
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
            String sql = "DELETE FROM Compatibilidade WHERE ID_Compatibilidade = ?";
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1, id);
            int rows = pstm.executeUpdate();
            if (rows == 1) {
                return Resultado.sucesso("Compatibilidade removida", true);
            }
            return Resultado.erro("Compatibilidade não encontrada");
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao deletar compatibilidade: " + e.getMessage());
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
