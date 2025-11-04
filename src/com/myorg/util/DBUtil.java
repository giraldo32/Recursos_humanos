package com.myorg.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    private static final String URL = "jdbc:postgresql://localhost:5432/Recursos_humanos";
    private static final String USER = "postgres";
    private static final String PASSWORD = "admin";

    static {
        try {
            Class.forName("org.postgresql.Driver");
            System.out.println("✓ Driver PostgreSQL cargado correctamente");
        } catch (ClassNotFoundException e) {
            System.err.println("✗ Error: No se encontró el driver de PostgreSQL");
            System.err.println("  Asegúrate de tener postgresql.jar en la carpeta lib/");
            throw new ExceptionInInitializerError(e);
        }
    }

    public static Connection getConnection() throws SQLException {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✓ Conexión a PostgreSQL establecida");
            return conn;
        } catch (SQLException e) {
            System.err.println("✗ Error al conectar con PostgreSQL:");
            System.err.println("  URL: " + URL);
            System.err.println("  Usuario: " + USER);
            System.err.println("  Error: " + e.getMessage());
            throw e;
        }
    }
    
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("✓ Conexión cerrada");
            } catch (SQLException e) {
                System.err.println("✗ Error al cerrar conexión: " + e.getMessage());
            }
        }
    }
}