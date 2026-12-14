package com.cesur.gestionalumnos.config;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConfig {
    
    private static final String URL = "jdbc:postgresql://localhost:5432/gestion_alumnos";
    private static final String USERNAME = "dam"; 
    private static final String PASSWORD = "dam123";

    private DatabaseConfig() {
        // evita crear instancias de esta clase.
    }

    public static Connection getConnection() throws SQLException {
        return java.sql.DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
