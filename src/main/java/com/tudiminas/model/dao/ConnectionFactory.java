package com.tudiminas.model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ConnectionFactory {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/delivery?useSSL=false";
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_USER = "Loki";
    private static final String DB_PASSWORD = "Lo_ki072ll";
    private static ConnectionFactory instance;

    private ConnectionFactory() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException var2) {
            throw new RuntimeException("Driver do banco de dados não encontrado.");
        }
    }

    public static ConnectionFactory getInstance() {
        if (instance == null) {
            instance = new ConnectionFactory();
        }

        return instance;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/bdestudo?useSSL=false", "root", "123456");
    }

    public PreparedStatement getPreparedStatement(String sql) throws SQLException {
        Connection con = this.getConnection();
        return con.prepareStatement(sql, 1);
    }
}
