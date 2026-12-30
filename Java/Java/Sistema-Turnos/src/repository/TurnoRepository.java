/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository;
import java.util.List;
import java.util.Optional;
import model.EstadoTurno;
import model.Turno;
/**
 *
 * @author HP
 */
public interface TurnoRepository  extends CrudRepository<Turno, Integer>{
     Optional<Turno> buscarPorCodigo(String codigo);
    Optional<Turno> obtenerSiguientePendiente();
    List<Turno> listarPorEstado(EstadoTurno estado);
    int obtenerUltimoCorrelativo();
}
