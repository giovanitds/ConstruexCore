package br.com.construex.core.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Padrão Factory: Centraliza a criação de conexões com o banco de dados.
 * Permite configurar credenciais via variáveis de ambiente (boa prática de segurança),
 * mantendo valores padrão locais como fallback.
 */
public class ConnectionFactory {

    private static final String URL = System.getenv().getOrDefault(
            "CONSTRUEX_DB_URL",
            "jdbc:mysql://127.0.0.1:3306/construex_db?useSSL=false&allowPublicKeyRetrieval=true&useTimezone=true&serverTimezone=America/Sao_Paulo"
    );
    private static final String USUARIO = System.getenv().getOrDefault("CONSTRUEX_DB_USER", "root");
    private static final String SENHA = System.getenv().getOrDefault("CONSTRUEX_DB_PASS", "05071985Gi!");

    private ConnectionFactory() {
        // Evita instanciação desnecessária da fábrica utilitária
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC do MySQL não encontrado no classpath.", e);
        }
    }
}