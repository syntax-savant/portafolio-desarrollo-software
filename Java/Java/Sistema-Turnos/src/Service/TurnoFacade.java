/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;
import java.util.List;
import java.util.Optional;
import model.EstadoTurno;
import model.Turno;
import repository.TurnoRepository;
/**
 *
 * @author HP
 */
public class TurnoFacade {
   private final TurnoRepository repository;

    public TurnoFacade(TurnoRepository repository) {
        this.repository = repository;
    }

    public Turno generarTurno(String cliente, String servicio) {
        if (cliente == null || cliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío.");
        }
        if (servicio == null || servicio.trim().isEmpty()) {
            throw new IllegalArgumentException("El servicio no puede estar vacío.");
        }
        int siguiente = repository.obtenerUltimoCorrelativo() + 1;
        String codigo = String.format("T-%03d", siguiente);
        Turno nuevo = new Turno(codigo, cliente.trim(), servicio.trim());
        return repository.guardar(nuevo);
    }

    public Optional<Turno> llamarSiguienteTurno() {
        Optional<Turno> siguiente = repository.obtenerSiguientePendiente();
        if (siguiente.isPresent()) {
            Turno t = siguiente.get();
            t.setEstado(EstadoTurno.EN_ATENCION);
            repository.actualizar(t);
            return Optional.of(t);
        }
        return Optional.empty();
    }

    public boolean cambiarEstado(String codigo, EstadoTurno nuevoEstado) {
        Optional<Turno> opt = repository.buscarPorCodigo(codigo);
        if (opt.isPresent()) {
            Turno t = opt.get();
            t.setEstado(nuevoEstado);
            return repository.actualizar(t);
        }
        return false;
    }

    public boolean editarDatosTurno(String codigo, String nuevoCliente, String nuevoServicio) {
        Optional<Turno> opt = repository.buscarPorCodigo(codigo);
        if (opt.isPresent()) {
            Turno t = opt.get();
            if (!nuevoCliente.trim().isEmpty()) t.setCliente(nuevoCliente.trim());
            if (!nuevoServicio.trim().isEmpty()) t.setServicio(nuevoServicio.trim());
            return repository.actualizar(t);
        }
        return false;
    }

    public boolean eliminarTurno(String codigo) {
        Optional<Turno> opt = repository.buscarPorCodigo(codigo);
        return opt.map(turno -> repository.eliminar(turno.getIdTurno())).orElse(false);
    }

    public List<Turno> listarTodos() {
        return repository.listarTodos();
    }

    public List<Turno> listarPorEstado(EstadoTurno estado) {
        return repository.listarPorEstado(estado);
    }  
}
