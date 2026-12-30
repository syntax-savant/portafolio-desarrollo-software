/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Strategy;
import model.Contacto;
import repository.ContactoRepository;
import java.util.List;
/**
 *
 * @author HP
 */
public interface BusquedaStrategy {
    List<Contacto> buscar(ContactoRepository repository, String criterio);
}
