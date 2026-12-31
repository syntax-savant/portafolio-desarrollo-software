/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository;
import java.util.List;
import java.util.Optional;
import model.Libro;
/**
 *
 * @author HP
 */
public interface LibroRepository  extends CrudRepository<Libro,Integer>{
    Optional<Libro> buscarPorIsbn(String isbn);
    List<Libro> buscarPorTitulo(String titulo); 
}
