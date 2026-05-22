package com.tudiminas.model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ConnectionFactory {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/delivery?useSSL=false";
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_USER = "loki";
    private static final String DB_PASSWORD = "Lo_ki072ll";
    private static ConnectionFactory instance;

    private ConnectionFactory() {
        try {
            Class.forName(this.DB_DRIVER);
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
        return DriverManager.getConnection(this.DB_URL, this.DB_USER, this.DB_PASSWORD);
    }

    public PreparedStatement getPreparedStatement(String sql) throws SQLException {
        Connection con = this.getConnection();
        return con.prepareStatement(sql, 1);
    }
}
