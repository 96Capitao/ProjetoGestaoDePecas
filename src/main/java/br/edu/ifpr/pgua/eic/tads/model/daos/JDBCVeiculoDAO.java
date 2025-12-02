package br.edu.ifpr.pgua.eic.tads.model.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.github.hugoperlin.results.Resultado;
import br.edu.ifpr.pgua.eic.tads.model.Veiculo;
import br.edu.ifpr.pgua.eic.tads.model.FabricaConexoes;

public class JDBCVeiculoDAO implements VeiculoDAO {

    private FabricaConexoes fabrica;

    public JDBCVeiculoDAO(FabricaConexoes fabrica) {
        this.fabrica = fabrica;
    }

    private Veiculo mapearVeiculo(ResultSet rs) throws SQLException {
        int id = rs.getInt("ID_Veiculo");
        String marca = rs.getString("Marca");
        String modelo = rs.getString("Modelo");
        int ano = rs.getInt("Ano");
        return new Veiculo(id, marca, modelo, ano);
    }

    @Override
    public Resultado<Veiculo> salvar(Veiculo veiculo) {
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "INSERT INTO Veiculo (Marca, Modelo, Ano) VALUES (?,?,?)";
            PreparedStatement pstm = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstm.setString(1, veiculo.getMarca());
            pstm.setString(2, veiculo.getModelo());
            pstm.setInt(3, veiculo.getAno());

            int rows = pstm.executeUpdate();
            if (rows == 1) {
                try (ResultSet rs = pstm.getGeneratedKeys()) {
                    if (rs.next()) {
                        veiculo.setIdVeiculo(rs.getInt(1));
                    }
                }
                return Resultado.sucesso("Veículo cadastrado", veiculo);
            }
            return Resultado.erro("Erro ao cadastrar veículo");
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
    public Resultado<List<Veiculo>> listar() {
        List<Veiculo> lista = new ArrayList<>();
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "SELECT * FROM Veiculo ORDER BY Marca, Modelo, Ano";
            PreparedStatement pstm = con.prepareStatement(sql);
            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                lista.add(mapearVeiculo(rs));
            }
            return Resultado.sucesso("Lista de veículos", lista);
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao listar veículos: " + e.getMessage());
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
    public Resultado<Veiculo> buscarPorId(int id) {
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "SELECT * FROM Veiculo WHERE ID_Veiculo = ?";
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1, id);
            ResultSet rs = pstm.executeQuery();
            if (rs.next()) {
                return Resultado.sucesso("Veículo encontrado", mapearVeiculo(rs));
            }
            return Resultado.erro("Veículo não encontrado");
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao buscar veículo: " + e.getMessage());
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
    public Resultado<Boolean> atualizar(Veiculo veiculo) {
        Connection con = null;
        try {
            con = fabrica.getConnection();
            String sql = "UPDATE Veiculo SET Marca=?, Modelo=?, Ano=? WHERE ID_Veiculo=?";
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setString(1, veiculo.getMarca());
            pstm.setString(2, veiculo.getModelo());
            pstm.setInt(3, veiculo.getAno());
            pstm.setInt(4, veiculo.getIdVeiculo());

            int rows = pstm.executeUpdate();
            if (rows == 1) {
                return Resultado.sucesso("Veículo atualizado", true);
            }
            return Resultado.erro("Veículo não encontrado");
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao atualizar veículo: " + e.getMessage());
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
            String sql = "DELETE FROM Veiculo WHERE ID_Veiculo = ?";
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1, id);
            int rows = pstm.executeUpdate();
            if (rows == 1) {
                return Resultado.sucesso("Veículo removido", true);
            }
            return Resultado.erro("Veículo não encontrado");
        } catch (SQLException e) {
            e.printStackTrace();
            return Resultado.erro("Erro ao deletar veículo: " + e.getMessage());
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
