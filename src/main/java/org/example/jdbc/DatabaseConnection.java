package org.example.jdbc;

import lombok.extern.log4j.Log4j2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Log4j2
public class DatabaseConnection {
    /*private static final String URL = "jdbc:mysql://localhost:3306/la_boveda";
    private static final String USER = "root";
    private static final String PASSWORD = "alex061007";*/

    private static final String URL = "jdbc:mysql://uzfwyr9d3wyw6kdn:An64UDmwbHl71CVyoiSq@brncj0ea4my9fyixdqln-mysql.services.clever-cloud.com:3306/brncj0ea4my9fyixdqln";
    private static final String USER = "uzfwyr9d3wyw6kdn";
    private static final String PASSWORD = "An64UDmwbHl71CVyoiSq";


    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            log.error("Error al obtener la conexión: {}", e.getMessage());
            throw e;
        }
    }
}
