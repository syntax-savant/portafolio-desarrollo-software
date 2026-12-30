/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;
import config.ConexionDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import model.EstadoTurno;
import model.Turno;
/**
 *
 * @author HP
 */
public class TurnoRepositoryImpl implements TurnoRepository {
   private Connection getConn() {
        return ConexionDB.getInstancia().getConexion();
    }

    @Override
    public Turno guardar(Turno t) {
        String sql = "INSERT INTO turnos (codigo, cliente, servicio, estado) VALUES (?, ?, ?, ?) RETURNING id_turno, fecha_registro";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, t.getCodigo());
            ps.setString(2, t.getCliente());
            ps.setString(3, t.getServicio());
            ps.setString(4, t.getEstado().name());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                t.setIdTurno(rs.getInt("id_turno"));
                t.setFechaRegistro(rs.getTimestamp("fecha_registro").toLocalDateTime());
            }
            return t;
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar turno: " + e.getMessage());
        }
    }

    @Override
    public Optional<Turno> buscarPorId(Integer id) {
        String sql = "SELECT * FROM turnos WHERE id_turno = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return Optional.of(mapearTurno(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar turno por ID: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public Optional<Turno> buscarPorCodigo(String codigo) {
        String sql = "SELECT * FROM turnos WHERE UPPER(codigo) = UPPER(?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return Optional.of(mapearTurno(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar por código: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public List<Turno> listarTodos() {
        List<Turno> lista = new ArrayList<>();
        String sql = "SELECT * FROM turnos ORDER BY id_turno ASC";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearTurno(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar turnos: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<Turno> listarPorEstado(EstadoTurno estado) {
        List<Turno> lista = new ArrayList<>();
        String sql = "SELECT * FROM turnos WHERE estado = ? ORDER BY id_turno ASC";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, estado.name());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapearTurno(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al filtrar por estado: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public Optional<Turno> obtenerSiguientePendiente() {
        String sql = "SELECT * FROM turnos WHERE estado = 'PENDIENTE' ORDER BY id_turno ASC LIMIT 1";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return Optional.of(mapearTurno(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener siguiente turno: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public boolean actualizar(Turno t) {
        String sql = "UPDATE turnos SET cliente = ?, servicio = ?, estado = ? WHERE id_turno = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, t.getCliente());
            ps.setString(2, t.getServicio());
            ps.setString(3, t.getEstado().name());
            ps.setInt(4, t.getIdTurno());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar turno: " + e.getMessage());
        }
    }

    @Override
    public boolean eliminar(Integer id) {
        String sql = "DELETE FROM turnos WHERE id_turno = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar turno: " + e.getMessage());
        }
    }

    @Override
    public int obtenerUltimoCorrelativo() {
        String sql = "SELECT COALESCE(MAX(id_turno), 0) AS max_id FROM turnos";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("max_id");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener correlativo: " + e.getMessage());
        }
        return 0;
    }

    private Turno mapearTurno(ResultSet rs) throws SQLException {
        return new Turno(
                rs.getInt("id_turno"),
                rs.getString("codigo"),
                rs.getString("cliente"),
                rs.getString("servicio"),
                EstadoTurno.valueOf(rs.getString("estado")),
                rs.getTimestamp("fecha_registro").toLocalDateTime()
        );
    }  
}
