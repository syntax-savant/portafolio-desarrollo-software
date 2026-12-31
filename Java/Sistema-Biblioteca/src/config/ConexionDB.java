/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author HP
 */
public class ConexionDB {
    private static ConexionDB instancia;
    private Connection conexion;

    private static final String URL = "jdbc:postgresql://localhost:5432/bd_biblioteca";
    private static final String USER = "postgres";
    private static final String PASS = "tu_contraseña";

    private ConexionDB() {
        try {
            Class.forName("org.postgresql.Driver");
            this.conexion = DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException("Error al conectar con PostgreSQL: " + e.getMessage());
        }
    }

    public static synchronized ConexionDB getInstancia() {
        try {
            if (instancia == null || instancia.getConexion().isClosed()) {
                instancia = new ConexionDB();
            }
        } catch (SQLException e) {
            instancia = new ConexionDB();
        }
        return instancia;
    }

    public Connection getConexion() {
        return conexion;
    } 
    
}
