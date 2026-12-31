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
import model.CategoriaLibro;
import model.Libro;
/**
 *
 * @author HP
 */
public class LibroRepositoryImpl implements LibroRepository{
    private Connection getConn() {
        return ConexionDB.getInstancia().getConexion();
    }

    @Override
    public Libro guardar(Libro l) {
        String sql = "INSERT INTO libros (isbn, titulo, autor, categoria, stock_disponible) VALUES (?, ?, ?, ?, ?) RETURNING id_libro";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, l.getIsbn());
            ps.setString(2, l.getTitulo());
            ps.setString(3, l.getAutor());
            ps.setString(4, l.getCategoria().name());
            ps.setInt(5, l.getStockDisponible());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                l.setIdLibro(rs.getInt("id_libro"));
            }
            return l;
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar libro: " + e.getMessage());
        }
    }

    @Override
    public Optional<Libro> buscarPorId(Integer id) {
        String sql = "SELECT * FROM libros WHERE id_libro = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return Optional.of(mapearLibro(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar libro por ID: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public Optional<Libro> buscarPorIsbn(String isbn) {
        String sql = "SELECT * FROM libros WHERE UPPER(isbn) = UPPER(?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, isbn);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return Optional.of(mapearLibro(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar por ISBN: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public List<Libro> buscarPorTitulo(String titulo) {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros WHERE LOWER(titulo) LIKE LOWER(?) ORDER BY titulo ASC";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, "%" + titulo + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapearLibro(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar por titulo: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<Libro> listarTodos() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros ORDER BY id_libro ASC";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearLibro(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar libros: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean actualizar(Libro l) {
        String sql = "UPDATE libros SET isbn = ?, titulo = ?, autor = ?, categoria = ?, stock_disponible = ? WHERE id_libro = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, l.getIsbn());
            ps.setString(2, l.getTitulo());
            ps.setString(3, l.getAutor());
            ps.setString(4, l.getCategoria().name());
            ps.setInt(5, l.getStockDisponible());
            ps.setInt(6, l.getIdLibro());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar libro: " + e.getMessage());
        }
    }

    @Override
    public boolean eliminar(Integer id) {
        String sql = "DELETE FROM libros WHERE id_libro = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar libro (verifica que no tenga prestamos): " + e.getMessage());
        }
    }

    private Libro mapearLibro(ResultSet rs) throws SQLException {
        return new Libro(
                rs.getInt("id_libro"),
                rs.getString("isbn"),
                rs.getString("titulo"),
                rs.getString("autor"),
                CategoriaLibro.valueOf(rs.getString("categoria")),
                rs.getInt("stock_disponible")
        );
    }
}
