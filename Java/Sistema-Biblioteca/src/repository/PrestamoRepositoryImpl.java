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
import model.EstadoPrestamo;
import model.Prestamo;
/**
 *
 * @author HP
 */
public class PrestamoRepositoryImpl implements PrestamoRepository {
    private Connection getConn() {
        return ConexionDB.getInstancia().getConexion();
    }

    @Override
    public Prestamo registrarPrestamo(Prestamo p) {

        String sql = "INSERT INTO prestamos "
                + "(codigo_prestamo, id_libro, lector, fecha_prestamo, "
                + "fecha_devolucion_estimada, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?) RETURNING id_prestamo";

        try (PreparedStatement ps = getConn().prepareStatement(sql)) {

            ps.setString(1, p.getCodigoPrestamo());
            ps.setInt(2, p.getIdLibro());
            ps.setString(3, p.getLector());

            ps.setTimestamp(4, Timestamp.valueOf(p.getFechaPrestamo()));
            ps.setTimestamp(5, Timestamp.valueOf(p.getFechaDevolucionEstimada()));

            ps.setString(6, p.getEstado().name());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p.setIdPrestamo(rs.getInt("id_prestamo"));
                }
            }

            return p;

        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar prestamo: " + e.getMessage());
        }
    }

    @Override
    public boolean devolverPrestamo(String codigoPrestamo) {

        String sql = "UPDATE prestamos "
                + "SET estado = 'DEVUELTO', fecha_devolucion_real = CURRENT_DATE "
                + "WHERE UPPER(codigo_prestamo) = UPPER(?) AND estado = 'ACTIVO'";

        try (PreparedStatement ps = getConn().prepareStatement(sql)) {

            ps.setString(1, codigoPrestamo);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar devolucion: " + e.getMessage());
        }
    }

    @Override
    public Optional<Prestamo> buscarPorCodigo(String codigoPrestamo) {

        String sql = "SELECT * FROM fn_listar_prestamos_detalle() "
                + "WHERE UPPER(codigo_prestamo) = UPPER(?)";

        try (PreparedStatement ps = getConn().prepareStatement(sql)) {

            ps.setString(1, codigoPrestamo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearPrestamoDetalle(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar prestamo: " + e.getMessage());
        }

        return Optional.empty();
    }

    @Override
    public List<Prestamo> listarTodos() {

        List<Prestamo> lista = new ArrayList<>();

        String sql = "SELECT * FROM fn_listar_prestamos_detalle()";

        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(mapearPrestamoDetalle(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al listar prestamos: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public List<Prestamo> listarActivos() {

        List<Prestamo> lista = new ArrayList<>();

        String sql = "SELECT * FROM fn_listar_prestamos_detalle() "
                + "WHERE estado = 'ACTIVO'";

        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(mapearPrestamoDetalle(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al listar prestamos activos: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public int obtenerUltimoCorrelativo() {

        String sql = "SELECT COALESCE(MAX(id_prestamo), 0) AS max_id FROM prestamos";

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

    private Prestamo mapearPrestamoDetalle(ResultSet rs) throws SQLException {

        Prestamo p = new Prestamo();

        p.setIdPrestamo(rs.getInt("id_prestamo"));
        p.setCodigoPrestamo(rs.getString("codigo_prestamo"));
        p.setTituloLibro(rs.getString("titulo_libro"));
        p.setLector(rs.getString("lector"));

        p.setFechaPrestamo(
                rs.getTimestamp("fecha_prestamo").toLocalDateTime()
        );

        p.setFechaDevolucionEstimada(
                rs.getTimestamp("fecha_devolucion_estimada").toLocalDateTime()
        );

        p.setEstado(
                EstadoPrestamo.valueOf(rs.getString("estado"))
        );

        return p;
    }
}
