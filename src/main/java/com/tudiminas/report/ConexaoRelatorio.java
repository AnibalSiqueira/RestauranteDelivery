package com.tudiminas.report;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexão dedicada aos relatórios gerenciais.
 * Utiliza o mesmo banco de dados da aplicação (schema {@code delivery}),
 * podendo ser apontada para um banco de demonstração seedado por
 * {@code src/sql/seed_relatorios.sql}.
 */
public class ConexaoRelatorio {

    private static final String DB_URL = System.getenv("DB_URL");
    private static final String DB_DRIVER = System.getenv("DB_DRIVER") != null ? System.getenv("DB_DRIVER") : "com.mysql.cj.jdbc.Driver";
    private static final String DB_USER = System.getenv("DB_USER");
    private static final String DB_PASSWORD = System.getenv("DB_PASSWORD");

    static {
        try {
            Class.forName(DB_DRIVER);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver JDBC do MySQL não encontrado: " + DB_DRIVER, e);
        }
    }

    private ConexaoRelatorio() {
        // classe de utilitário, não instanciada
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public static void fechar(Connection con) {
        if (con != null) {
            try {
                con.close();
            } catch (SQLException ignored) {
            }
        }
    }
}
