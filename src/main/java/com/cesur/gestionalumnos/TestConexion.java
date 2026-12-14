package com.cesur.gestionalumnos;
import java.sql.Connection;
import java.sql.SQLException;

import com.cesur.gestionalumnos.config.DatabaseConfig;

public class TestConexion {
    public static void main(String[] args) {
        try (Connection connection = DatabaseConfig.getConnection()) {
            if (connection.isValid(2)) {
                System.out.println("Conexión válida.");
            } else {
                System.out.println("La conexión no es válida.");
            }
        } catch (SQLException e) {
            System.err.println("No se pudo conectar: " + e.getMessage());
        }
    }
    
}
