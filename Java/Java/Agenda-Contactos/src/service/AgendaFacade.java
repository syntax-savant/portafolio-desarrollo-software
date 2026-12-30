/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import model.CategoriaContacto;
import model.Contacto;
import repository.ContactoRepository;
import Strategy.BusquedaStrategy;
import java.util.List;
import java.util.Optional;
/**
 *
 * @author HP
 */
public class AgendaFacade {
    private final ContactoRepository repository;

    public AgendaFacade(ContactoRepository repository) {
        this.repository = repository;
    }

    public Contacto registrarContacto(String nombre, String apellido, String telefono, String correo, CategoriaContacto categoria) {
        if (nombre == null || nombre.trim().isEmpty() || apellido == null || apellido.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre y apellido son obligatorios.");
        }
        if (telefono == null || !telefono.trim().matches("\\d{7,15}")) {
            throw new IllegalArgumentException("El telefono debe contener entre 7 y 15 digitos.");
        }
        if (correo != null && !correo.trim().isEmpty() && (!correo.contains("@") || !correo.contains("."))) {
            throw new IllegalArgumentException("Formato de correo electronico invalido.");
        }
        if (repository.buscarPorTelefono(telefono.trim()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un contacto registrado con ese numero.");
        }

        Contacto nuevo = new Contacto.Builder()
                .nombre(nombre.trim())
                .apellido(apellido.trim())
                .telefono(telefono.trim())
                .correo(correo != null ? correo.trim() : "")
                .categoria(categoria)
                .favorito(false)
                .build();

        return repository.guardar(nuevo);
    }

    public List<Contacto> listarTodos() {
        return repository.listarTodos();
    }

    public List<Contacto> ejecutarBusqueda(BusquedaStrategy estrategia, String criterio) {
        return estrategia.buscar(repository, criterio.trim());
    }

    public List<Contacto> listarFavoritos() {
        return repository.listarFavoritos();
    }

    public List<String> obtenerResumenPorCategoria() {
        return repository.obtenerResumenPorCategoria();
    }

    public boolean alternarFavorito(int idContacto) {
        Optional<Contacto> opt = repository.buscarPorId(idContacto);
        if (opt.isPresent()) {
            Contacto c = opt.get();
            c.setFavorito(!c.isFavorito());
            return repository.actualizar(c);
        }
        return false;
    }

    public boolean editarContacto(int idContacto, String nombre, String apellido, String telefono, String correo, CategoriaContacto categoria) {
        Optional<Contacto> opt = repository.buscarPorId(idContacto);
        if (opt.isPresent()) {
            Contacto c = opt.get();
            if (!nombre.trim().isEmpty()) c.setNombre(nombre.trim());
            if (!apellido.trim().isEmpty()) c.setApellido(apellido.trim());
            if (!telefono.trim().isEmpty()) c.setTelefono(telefono.trim());
            if (!correo.trim().isEmpty()) c.setCorreo(correo.trim());
            if (categoria != null) c.setCategoria(categoria);
            return repository.actualizar(c);
        }
        return false;
    }

    public boolean eliminarContacto(int idContacto) {
        return repository.eliminar(idContacto);
    }
}
