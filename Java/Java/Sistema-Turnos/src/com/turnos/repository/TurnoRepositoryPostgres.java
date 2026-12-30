package com.turnos.repository;

import com.turnos.config.ConexionDB;
import com.turnos.model.Cliente;
import com.turnos.model.Turno;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TurnoRepositoryPostgres implements Repositorio<Turno, String> {
    private final Connection conn = ConexionDB.getInstancia().getConexion();

    @Override
    public boolean guardar(Turno t) {
        String sql = "INSERT INTO turnos (codigo, id_cliente, estado) VALUES (?, ?, ?) RETURNING id_turno";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, t.getCodigo());
            ps.setInt(2, t.getCliente().getId());
            ps.setString(3, t.getEstado());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                t.setId(rs.getInt("id_turno"));
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error SQL: " + e.getMessage());
        }
        return false;
    }

    @Override
    public Turno buscarPorClave(String codigo) {
        String sql = "SELECT t.id_turno, t.codigo, t.estado, c.id_cliente, c.dni, c.nombre " +
                     "FROM turnos t INNER JOIN clientes c ON t.id_cliente = c.id_cliente WHERE t.codigo = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Cliente c = new Cliente(
                    rs.getInt("id_cliente"),
                    rs.getString("dni"),
                    rs.getString("nombre")
                );
                return new Turno(
                    rs.getInt("id_turno"),
                    rs.getString("codigo"),
                    c,
                    rs.getString("estado")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error SQL: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Turno> listarTodos() {
        List<Turno> lista = new ArrayList<>();
        String sql = "SELECT t.id_turno, t.codigo, t.estado, c.id_cliente, c.dni, c.nombre " +
                     "FROM turnos t INNER JOIN clientes c ON t.id_cliente = c.id_cliente ORDER BY t.id_turno ASC";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Cliente c = new Cliente(
                    rs.getInt("id_cliente"),
                    rs.getString("dni"),
                    rs.getString("nombre")
                );
                lista.add(new Turno(
                    rs.getInt("id_turno"),
                    rs.getString("codigo"),
                    c,
                    rs.getString("estado")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error SQL: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean actualizar(Turno t) {
        String sql = "UPDATE turnos SET estado = ? WHERE codigo = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, t.getEstado());
            ps.setString(2, t.getCodigo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error SQL: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean eliminar(String codigo) {
        String sql = "DELETE FROM turnos WHERE codigo = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error SQL: " + e.getMessage());
        }
        return false;
    }
}
