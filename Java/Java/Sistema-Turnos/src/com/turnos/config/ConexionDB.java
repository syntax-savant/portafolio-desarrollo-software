package com.turnos.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static ConexionDB instancia;
    private Connection conexion;

    private static final String URL = "jdbc:postgresql://localhost:5432/sistema_turnos";
    private static final String USER = "postgres";
    private static final String PASSWORD = "tu_contraseña.";

    private ConexionDB() {
        try {
            Class.forName("org.postgresql.Driver");
            this.conexion = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static synchronized ConexionDB getInstancia() {
        if (instancia == null) {
            instancia = new ConexionDB();
        } else {
            try {
                if (instancia.getConexion().isClosed()) {
                    instancia = new ConexionDB();
                }
            } catch (SQLException e) {
                instancia = new ConexionDB();
            }
        }
        return instancia;
    }

    public Connection getConexion() {
        return conexion;
    }
}
