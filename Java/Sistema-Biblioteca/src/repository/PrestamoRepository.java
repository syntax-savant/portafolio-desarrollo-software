/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository;
import java.util.List;
import java.util.Optional;
import model.Prestamo;
/**
 *
 * @author HP
 */
public interface PrestamoRepository {
  Prestamo registrarPrestamo(Prestamo prestamo);
    boolean devolverPrestamo(String codigoPrestamo);
    Optional<Prestamo> buscarPorCodigo(String codigoPrestamo);
    List<Prestamo> listarTodos();
    List<Prestamo> listarActivos();
    int obtenerUltimoCorrelativo();  
}
