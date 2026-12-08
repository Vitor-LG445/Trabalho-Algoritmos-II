package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {
    private static final String URL = "jdbc:mysql://localhost:3306/sistema_agendamento?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "systemApplication";
    private static final String PASS = "Pass";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao banco de daados: " + e.getMessage(), e);
        }
    }
}
