/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository;

import model.CategoriaContacto;
import model.Contacto;
import java.util.List;
import java.util.Optional;
/**
 *
 * @author HP
 */
public interface ContactoRepository extends CrudRepository<Contacto, Integer>{
     Optional<Contacto> buscarPorTelefono(String telefono);
    List<Contacto> buscarPorNombre(String texto);
    List<Contacto> listarPorCategoria(CategoriaContacto categoria);
    List<Contacto> listarFavoritos();
    List<String> obtenerResumenPorCategoria();
    
    
}
