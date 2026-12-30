/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository;
import java.util.List;
import java.util.Optional;
/**
 *
 * @author HP
 */
public interface CrudRepository <T, ID>{
     T guardar(T entidad);
    Optional<T> buscarPorId(ID id);
    List<T> listarTodos();
    boolean actualizar(T entidad);
    boolean eliminar(ID id);
}
