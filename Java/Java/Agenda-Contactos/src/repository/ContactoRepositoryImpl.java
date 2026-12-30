/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;
import config.ConexionDB;
import model.CategoriaContacto;
import model.Contacto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
/**
 *
 * @author HP
 */
public class ContactoRepositoryImpl implements ContactoRepository {
    private Connection getConn() {
        return ConexionDB.getInstancia().getConexion();
    }

    @Override
    public Contacto guardar(Contacto c) {
        String sql = "INSERT INTO contactos (nombre, apellido, telefono, correo, id_categoria, favorito) " +
                     "VALUES (?, ?, ?, ?, (SELECT id_categoria FROM categorias WHERE nombre = ?), ?) " +
                     "RETURNING id_contacto";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellido());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getCorreo());
            ps.setString(5, c.getCategoria().name());
            ps.setBoolean(6, c.isFavorito());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                c.setIdContacto(rs.getInt("id_contacto"));
            }
            return c;
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar contacto: " + e.getMessage());
        }
    }

    @Override
    public Optional<Contacto> buscarPorId(Integer id) {
        String sql = "SELECT c.id_contacto, c.nombre, c.apellido, c.telefono, c.correo, " +
                     "cat.nombre AS categoria, c.favorito " +
                     "FROM contactos c " +
                     "INNER JOIN categorias cat ON c.id_categoria = cat.id_categoria " +
                     "WHERE c.id_contacto = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return Optional.of(mapearContacto(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar por ID: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public Optional<Contacto> buscarPorTelefono(String telefono) {
        String sql = "SELECT c.id_contacto, c.nombre, c.apellido, c.telefono, c.correo, " +
                     "cat.nombre AS categoria, c.favorito " +
                     "FROM contactos c " +
                     "INNER JOIN categorias cat ON c.id_categoria = cat.id_categoria " +
                     "WHERE c.telefono = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, telefono);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return Optional.of(mapearContacto(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar por telefono: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public List<Contacto> buscarPorNombre(String texto) {
        List<Contacto> lista = new ArrayList<>();
        String sql = "SELECT c.id_contacto, c.nombre, c.apellido, c.telefono, c.correo, " +
                     "cat.nombre AS categoria, c.favorito " +
                     "FROM contactos c " +
                     "INNER JOIN categorias cat ON c.id_categoria = cat.id_categoria " +
                     "WHERE LOWER(c.nombre || ' ' || c.apellido) LIKE LOWER(?) " +
                     "ORDER BY c.nombre ASC";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, "%" + texto + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapearContacto(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar por nombre: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<Contacto> listarTodos() {
        List<Contacto> lista = new ArrayList<>();
        String sql = "SELECT * FROM fn_listar_contactos_detalle()";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearContacto(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar contactos: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<Contacto> listarPorCategoria(CategoriaContacto categoria) {
        List<Contacto> lista = new ArrayList<>();
        String sql = "SELECT c.id_contacto, c.nombre, c.apellido, c.telefono, c.correo, " +
                     "cat.nombre AS categoria, c.favorito " +
                     "FROM contactos c " +
                     "INNER JOIN categorias cat ON c.id_categoria = cat.id_categoria " +
                     "WHERE cat.nombre = ? " +
                     "ORDER BY c.nombre ASC";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, categoria.name());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapearContacto(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al filtrar por categoria: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<Contacto> listarFavoritos() {
        List<Contacto> lista = new ArrayList<>();
        String sql = "SELECT * FROM fn_listar_contactos_detalle() WHERE favorito = TRUE";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearContacto(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar favoritos: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<String> obtenerResumenPorCategoria() {
        List<String> reporte = new ArrayList<>();
        String sql = "SELECT * FROM fn_resumen_por_categoria()";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                String linea = String.format("Categoria: %-10s | Total: %-3d | Favoritos: %d",
                        rs.getString("categoria_nombre"),
                        rs.getLong("total_contactos"),
                        rs.getLong("total_favoritos"));
                reporte.add(linea);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al generar resumen con cursor: " + e.getMessage());
        }
        return reporte;
    }

    @Override
    public boolean actualizar(Contacto c) {
        String sql = "UPDATE contactos SET nombre = ?, apellido = ?, telefono = ?, correo = ?, " +
                     "id_categoria = (SELECT id_categoria FROM categorias WHERE nombre = ?), favorito = ? " +
                     "WHERE id_contacto = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellido());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getCorreo());
            ps.setString(5, c.getCategoria().name());
            ps.setBoolean(6, c.isFavorito());
            ps.setInt(7, c.getIdContacto());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar contacto: " + e.getMessage());
        }
    }

    @Override
    public boolean eliminar(Integer id) {
        String sql = "DELETE FROM contactos WHERE id_contacto = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar contacto: " + e.getMessage());
        }
    }

    private Contacto mapearContacto(ResultSet rs) throws SQLException {
        return new Contacto.Builder()
                .idContacto(rs.getInt("id_contacto"))
                .nombre(rs.getString("nombre"))
                .apellido(rs.getString("apellido"))
                .telefono(rs.getString("telefono"))
                .correo(rs.getString("correo"))
                .categoria(CategoriaContacto.valueOf(rs.getString("categoria")))
                .favorito(rs.getBoolean("favorito"))
                .build();
    }
}