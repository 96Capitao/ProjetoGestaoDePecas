package br.edu.ifpr.pgua.eic.tads.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import br.edu.ifpr.pgua.eic.tads.utils.Env;

public class FabricaConexoes {

    private static final int MAX_CONNECTIONS = 5;
    private final String URL_DB;
    private final String DB_NAME;
    private final String USER;
    private final String PASSWORD;
    private final String CON_STRING;

    private Connection[] conexoes;

    private static FabricaConexoes instance;

    private FabricaConexoes() {
        conexoes = new Connection[MAX_CONNECTIONS];
        URL_DB = Env.get("DB_URL", "jdbc:mysql://localhost:3306");
        DB_NAME = Env.get("DB_NAME", "gestao_pecas_db");
        CON_STRING = URL_DB + "/" + DB_NAME;
        USER = Env.get("DB_USER", "root");
        PASSWORD = Env.get("DB_PASSWORD", "");
    }

    public static FabricaConexoes getInstance() {
        if (instance != null) {
            return instance;
        }
        instance = new FabricaConexoes();
        return instance;
    }

    public Connection getConnection() throws SQLException {
        for (int i = 0; i < MAX_CONNECTIONS; i++) {
            if (instance.conexoes[i] == null || instance.conexoes[i].isClosed()) {
                instance.conexoes[i] = DriverManager.getConnection(CON_STRING, USER, PASSWORD);
                return instance.conexoes[i];
            }
        }
        throw new SQLException("Máximo de conexões atingido");
    }

    public void verificarOuCriarTabelas() {
        try (Connection con = DriverManager.getConnection(CON_STRING, USER, PASSWORD);
                Statement stmt = con.createStatement()) {

            // Tabela Lojas
            String sqlLojas = "CREATE TABLE IF NOT EXISTS Lojas (" +
                    "ID_Loja INT PRIMARY KEY AUTO_INCREMENT, " +
                    "Nome_Loja VARCHAR(100) NOT NULL, " +
                    "CNPJ VARCHAR(18) UNIQUE NOT NULL, " +
                    "Endereco VARCHAR(255), " +
                    "Email VARCHAR(100), " +
                    "Telefone VARCHAR(20)" +
                    ")";
            stmt.execute(sqlLojas);
            System.out.println("✓ Tabela Lojas verificada/criada");

            // Tabela Clientes
            String sqlClientes = "CREATE TABLE IF NOT EXISTS Clientes (" +
                    "ID_Cliente INT PRIMARY KEY AUTO_INCREMENT, " +
                    "Nome_RazaoSocial VARCHAR(100) NOT NULL, " +
                    "CPF_CNPJ VARCHAR(18) UNIQUE NOT NULL, " +
                    "Tipo_Cliente CHAR(1) NOT NULL, " +
                    "Endereco VARCHAR(255), " +
                    "Telefone VARCHAR(20), " +
                    "Email VARCHAR(100), " +
                    "CHECK (Tipo_Cliente IN ('P', 'J'))" +
                    ")";
            stmt.execute(sqlClientes);
            System.out.println("✓ Tabela Clientes verificada/criada");

            // Tabela Veiculo
            String sqlVeiculo = "CREATE TABLE IF NOT EXISTS Veiculo (" +
                    "ID_Veiculo INT PRIMARY KEY AUTO_INCREMENT, " +
                    "Marca VARCHAR(50) NOT NULL, " +
                    "Modelo VARCHAR(50) NOT NULL, " +
                    "Ano INT NOT NULL, " +
                    "UNIQUE (Marca, Modelo, Ano)" +
                    ")";
            stmt.execute(sqlVeiculo);
            System.out.println("✓ Tabela Veiculo verificada/criada");

            // Tabela Pecas
            String sqlPecas = "CREATE TABLE IF NOT EXISTS Pecas (" +
                    "ID_Pecas INT PRIMARY KEY AUTO_INCREMENT, " +
                    "Nome VARCHAR(100) NOT NULL, " +
                    "Descricao TEXT, " +
                    "Preco_Venda DECIMAL(10, 2) NOT NULL, " +
                    "Preco_Compra DECIMAL(10, 2), " +
                    "Localizacao VARCHAR(50), " +
                    "Quantidade INT NOT NULL, " +
                    "ID_Loja INT NOT NULL, " +
                    "FOREIGN KEY (ID_Loja) REFERENCES Lojas(ID_Loja)" +
                    ")";
            stmt.execute(sqlPecas);
            System.out.println("✓ Tabela Pecas verificada/criada");

            // Tabela Compatibilidade
            String sqlCompatibilidade = "CREATE TABLE IF NOT EXISTS Compatibilidade (" +
                    "ID_Compatibilidade INT PRIMARY KEY AUTO_INCREMENT, " +
                    "ID_Pecas INT NOT NULL, " +
                    "ID_Veiculo INT NOT NULL, " +
                    "Observacao VARCHAR(255), " +
                    "FOREIGN KEY (ID_Pecas) REFERENCES Pecas(ID_Pecas), " +
                    "FOREIGN KEY (ID_Veiculo) REFERENCES Veiculo(ID_Veiculo), " +
                    "UNIQUE (ID_Pecas, ID_Veiculo)" +
                    ")";
            stmt.execute(sqlCompatibilidade);
            System.out.println("✓ Tabela Compatibilidade verificada/criada");

            // Tabela Venda
            String sqlVenda = "CREATE TABLE IF NOT EXISTS Venda (" +
                    "ID_Venda INT PRIMARY KEY AUTO_INCREMENT, " +
                    "ID_Cliente INT NOT NULL, " +
                    "Data_Venda DATETIME NOT NULL, " +
                    "Valor_Total DECIMAL(10, 2) NOT NULL, " +
                    "FOREIGN KEY (ID_Cliente) REFERENCES Clientes(ID_Cliente)" +
                    ")";
            stmt.execute(sqlVenda);
            System.out.println("✓ Tabela Venda verificada/criada");

            // Tabela Pedido
            String sqlPedido = "CREATE TABLE IF NOT EXISTS Pedido (" +
                    "ID_Pedido INT PRIMARY KEY AUTO_INCREMENT, " +
                    "ID_Venda INT NOT NULL, " +
                    "ID_Pecas INT NOT NULL, " +
                    "Quantidade_Pedido INT NOT NULL, " +
                    "Preco_Unitario DECIMAL(10, 2) NOT NULL, " +
                    "FOREIGN KEY (ID_Venda) REFERENCES Venda(ID_Venda), " +
                    "FOREIGN KEY (ID_Pecas) REFERENCES Pecas(ID_Pecas), " +
                    "UNIQUE (ID_Venda, ID_Pecas)" +
                    ")";
            stmt.execute(sqlPedido);
            System.out.println("✓ Tabela Pedido verificada/criada");

        } catch (SQLException e) {
            System.err.println("✗ Erro ao criar as tabelas: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
