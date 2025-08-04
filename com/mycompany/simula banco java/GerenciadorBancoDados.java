package com.mycompany.mateus;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// --- Exemplo de Polimorfismo com Classes ---

// 1. A interface continua a mesma, definindo um contrato comum.
interface ResultadoVerificacao {}


public class GerenciadorBancoDados {
    private Connection conexao;

    /**
     * Estabelece a conexão com o ficheiro da base de dados SQLite.
     * Se o ficheiro 'empresa.db' não existir, ele será criado automaticamente.
     */
    public void conectar() {
        try {
            String url = "jdbc:sqlite:empresa.db";
            this.conexao = DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.err.println("Erro ao conectar à base de dados: " + e.getMessage());
        }
    }

    /**
     * Fecha a conexão com a base de dados para libertar recursos.
     */
    public void desconectar() {
        try {
            if (this.conexao != null && !this.conexao.isClosed()) {
                this.conexao.close();
            }
        } catch (SQLException e) {
            System.err.println("Erro ao desconectar da base de dados: " + e.getMessage());
        }
    }

    /**
     * Prepara a base de dados, criando todas as tabelas necessárias e inserindo dados padrão.
     * Este método deve ser chamado uma vez quando a aplicação inicia.
     */
    public void inicializarBanco() {
        conectar();
        criarTabelaUsuarios();
        criarTabelaTransacoes();
        criarTabelaAtendentes();
        inserirUtilizadorPadrao();
        inserirAtendentesPadrao();
        desconectar();
    }

    /**
     * Cria a tabela 'usuarios' para armazenar credenciais de login.
     */
    public void criarTabelaUsuarios() {
        String sql = "CREATE TABLE IF NOT EXISTS usuarios ("
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + " usuario TEXT NOT NULL UNIQUE,"
                + " senha TEXT NOT NULL"
                + ");";
        try (Statement stmt = this.conexao.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Erro ao criar a tabela 'usuarios': " + e.getMessage());
        }
    }

    /**
     * Cria a tabela 'transacoes' para armazenar o histórico de transações.
     */
    public void criarTabelaTransacoes() {
        String sql = "CREATE TABLE IF NOT EXISTS transacoes ("
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + " descricao TEXT NOT NULL,"
                + " valor REAL NOT NULL,"
                + " data TEXT NOT NULL"
                + ");";
        try (Statement stmt = this.conexao.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Erro ao criar a tabela 'transacoes': " + e.getMessage());
        }
    }

    /**
     * Cria a tabela 'atendentes' para armazenar tokens de validação.
     */
    public void criarTabelaAtendentes() {
        String sql = "CREATE TABLE IF NOT EXISTS atendentes ("
                + " token TEXT PRIMARY KEY,"
                + " nome TEXT NOT NULL"
                + ");";
        try (Statement stmt = this.conexao.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Erro ao criar a tabela 'atendentes': " + e.getMessage());
        }
    }

    /**
     * Insere um utilizador 'admin' com senha '1234' para facilitar o primeiro acesso.
     * Só insere se o utilizador ainda não existir.
     */
    private void inserirUtilizadorPadrao() {
        String sqlCheck = "SELECT COUNT(*) FROM usuarios WHERE usuario = ?";
        String sqlInsert = "INSERT INTO usuarios(usuario, senha) VALUES(?, ?)";
        try (PreparedStatement pstmtCheck = this.conexao.prepareStatement(sqlCheck)) {
            pstmtCheck.setString(1, "admin");
            ResultSet rs = pstmtCheck.executeQuery();
            if (rs.next() && rs.getInt(1) == 0) {
                try (PreparedStatement pstmtInsert = this.conexao.prepareStatement(sqlInsert)) {
                    pstmtInsert.setString(1, "admin");
                    pstmtInsert.setString(2, "1234");
                    pstmtInsert.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao inserir utilizador padrão: " + e.getMessage());
        }
    }

    /**
     * Insere dois atendentes com tokens para teste da funcionalidade de validação.
     * Só insere se a tabela de atendentes estiver vazia.
     */
    public void inserirAtendentesPadrao() {
        String sqlCheck = "SELECT COUNT(*) FROM atendentes";
        String sqlInsert = "INSERT INTO atendentes(token, nome) VALUES(?, ?)";
        try (Statement checkStmt = conexao.createStatement();
             ResultSet rs = checkStmt.executeQuery(sqlCheck)) {
            if (rs.next() && rs.getInt(1) == 0) {
                try (PreparedStatement pstmt = conexao.prepareStatement(sqlInsert)) {
                    pstmt.setString(1, "TK123BR");
                    pstmt.setString(2, "Ana Silva");
                    pstmt.executeUpdate();

                    pstmt.setString(1, "TK456SP");
                    pstmt.setString(2, "Carlos Souza");
                    pstmt.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao inserir atendentes padrão: " + e.getMessage());
        }
    }

    /**
     * Compara o utilizador e senha fornecidos com os dados na tabela 'usuarios'.
     * @return true se as credenciais forem válidas, false caso contrário.
     */
    public boolean verificarLogin(String usuario, String senha) {
        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND senha = ?";
        conectar();
        try (PreparedStatement pstmt = this.conexao.prepareStatement(sql)) {
            pstmt.setString(1, usuario);
            pstmt.setString(2, senha);
            ResultSet rs = pstmt.executeQuery();
            return rs.next(); // Se encontrar uma linha, retorna true
        } catch (SQLException e) {
            System.err.println("Erro ao verificar login: " + e.getMessage());
            return false;
        } finally {
            desconectar();
        }
    }

    /**
     * Insere uma nova linha na tabela 'transacoes'.
     * @return true se a inserção for bem-sucedida, false caso contrário.
     */
    public boolean inserirTransacao(String descricao, double valor) {
        String sql = "INSERT INTO transacoes(descricao, valor, data) VALUES(?, ?, ?)";
        conectar();
        try (PreparedStatement pstmt = this.conexao.prepareStatement(sql)) {
            pstmt.setString(1, descricao);
            pstmt.setDouble(2, valor);
            pstmt.setString(3, new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date()));
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir transação: " + e.getMessage());
            return false;
        } finally {
            desconectar();
        }
    }

    /**
     * Consulta a base de dados e retorna todas as transações, das mais recentes para as mais antigas.
     * @return Uma lista de objetos 'Transacao'.
     */
    public List<Transacao> buscarTodasTransacoes() {
        List<Transacao> transacoes = new ArrayList<>();
        String sql = "SELECT descricao, valor, data FROM transacoes ORDER BY id DESC";
        conectar();
        try (Statement stmt = this.conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                transacoes.add(new Transacao(
                        rs.getString("descricao"),
                        rs.getDouble("valor"),
                        rs.getString("data")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar transações: " + e.getMessage());
        } finally {
            desconectar();
        }
        return transacoes;
    }

    /**
     * Procura um token na tabela 'atendentes'.
     * @return Um objeto 'Sucesso' com o nome do atendente se encontrado, ou um objeto 'Falha' se não.
     */
    public ResultadoVerificacao verificarToken(String token) {
        String sql = "SELECT nome FROM atendentes WHERE token = ?";
        conectar();
        try (PreparedStatement pstmt = this.conexao.prepareStatement(sql)) {
            pstmt.setString(1, token);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Sucesso(rs.getString("nome"));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao verificar token: " + e.getMessage());
        } finally {
            desconectar();
        }
        return new Falha();
    }
}
