package com.turnos.repository;

import java.util.List;

public interface Repositorio<T, K> {
    boolean guardar(T entidad);
    T buscarPorClave(K clave);
    List<T> listarTodos();
    boolean actualizar(T entidad);
    boolean eliminar(K clave);
}
