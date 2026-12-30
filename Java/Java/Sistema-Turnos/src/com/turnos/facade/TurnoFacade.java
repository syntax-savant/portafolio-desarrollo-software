package com.turnos.facade;

import com.turnos.model.Cliente;
import com.turnos.model.Turno;
import com.turnos.repository.ClienteRepositoryPostgres;
import com.turnos.repository.Repositorio;
import com.turnos.repository.TurnoRepositoryPostgres;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class TurnoFacade {
    private final Repositorio<Cliente, String> clienteRepo;
    private final Repositorio<Turno, String> turnoRepo;
    private final Map<String, Cliente> mapaClientes;
    private final Queue<Turno> colaPendientes;
    private int correlativo;

    public TurnoFacade() {
        this.clienteRepo = new ClienteRepositoryPostgres();
        this.turnoRepo = new TurnoRepositoryPostgres();
        this.mapaClientes = new HashMap<>();
        this.colaPendientes = new LinkedList<>();
        sincronizar();
    }

    private void sincronizar() {
        mapaClientes.clear();
        colaPendientes.clear();
        for (Cliente c : clienteRepo.listarTodos()) {
            mapaClientes.put(c.getDni(), c);
        }
        List<Turno> todos = turnoRepo.listarTodos();
        int maxNum = 0;
        for (Turno t : todos) {
            if ("PENDIENTE".equals(t.getEstado())) {
                colaPendientes.offer(t);
            }
            try {
                int num = Integer.parseInt(t.getCodigo().replace("T-", ""));
                if (num > maxNum) maxNum = num;
            } catch (NumberFormatException ignored) {}
        }
        correlativo = maxNum + 1;
    }

    public boolean registrarCliente(String dni, String nombre) {
        if (mapaClientes.containsKey(dni)) return false;
        Cliente c = new Cliente(dni, nombre);
        if (clienteRepo.guardar(c)) {
            mapaClientes.put(dni, c);
            return true;
        }
        return false;
    }

    public Cliente buscarCliente(String dni) {
        return mapaClientes.get(dni);
    }

    public List<Cliente> listarClientes() {
        return new ArrayList<>(mapaClientes.values());
    }

    public boolean actualizarCliente(String dni, String nuevoNombre) {
        Cliente c = mapaClientes.get(dni);
        if (c == null) return false;
        c.setNombre(nuevoNombre);
        return clienteRepo.actualizar(c);
    }

    public boolean eliminarCliente(String dni) {
        if (clienteRepo.eliminar(dni)) {
            sincronizar();
            return true;
        }
        return false;
    }

    public Turno generarTurno(String dni) {
        Cliente c = mapaClientes.get(dni);
        if (c == null) return null;
        String codigo = "T-" + String.format("%03d", correlativo++);
        Turno t = new Turno(codigo, c);
        if (turnoRepo.guardar(t)) {
            colaPendientes.offer(t);
            return t;
        }
        return null;
    }

    public Turno atenderSiguiente() {
        Turno t = colaPendientes.poll();
        if (t != null) {
            t.setEstado("ATENDIDO");
            turnoRepo.actualizar(t);
        }
        return t;
    }

    public boolean cancelarTurno(String codigo) {
        Turno t = turnoRepo.buscarPorClave(codigo);
        if (t != null && "PENDIENTE".equals(t.getEstado())) {
            t.setEstado("CANCELADO");
            if (turnoRepo.actualizar(t)) {
                colaPendientes.removeIf(item -> item.getCodigo().equalsIgnoreCase(codigo));
                return true;
            }
        }
        return false;
    }

    public boolean eliminarTurno(String codigo) {
        if (turnoRepo.eliminar(codigo)) {
            sincronizar();
            return true;
        }
        return false;
    }

    public List<Turno> verColaEspera() {
        return new ArrayList<>(colaPendientes);
    }

    public List<Turno> verHistorial() {
        return turnoRepo.listarTodos();
    }
}
