/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Strategy;
import model.CategoriaContacto;
import model.Contacto;
import repository.ContactoRepository;
import java.util.List;
/**
 *
 * @author HP
 */
public class BusquedaPorCategoria implements BusquedaStrategy {
    @Override
    public List<Contacto> buscar(ContactoRepository repository, String criterio) {
        CategoriaContacto cat = CategoriaContacto.valueOf(criterio.toUpperCase());
        return repository.listarPorCategoria(cat);
    }
}
