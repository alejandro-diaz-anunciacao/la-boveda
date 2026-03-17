package org.example.jdbc;

import lombok.extern.log4j.Log4j2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Log4j2
public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/la_boveda";
    private static final String USER = "root";
    private static final String PASSWORD = "alex061007";


    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            log.error("Error al obtener la conexión: {}", e.getMessage());
            throw e;
        }
    }
}
