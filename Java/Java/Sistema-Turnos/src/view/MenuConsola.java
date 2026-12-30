/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import model.EstadoTurno;
import model.Turno;
import Service.TurnoFacade;
/**
 *
 * @author HP
 */
public class MenuConsola {
    private final TurnoFacade facade;
    private final Scanner sc;

    public MenuConsola(TurnoFacade facade) {
        this.facade = facade;
        this.sc = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n========= SISTEMA DE GESTIÓN DE TURNOS =========");
            System.out.println("1. Generar nuevo turno");
            System.out.println("2. Llamar siguiente turno en espera");
            System.out.println("3. Listar todos los turnos");
            System.out.println("4. Filtrar turnos por estado");
            System.out.println("5. Cambiar estado de un turno");
            System.out.println("6. Editar datos de un turno");
            System.out.println("7. Eliminar un turno");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1 -> registrar();
                case 2 -> llamarSiguiente();
                case 3 -> mostrarLista(facade.listarTodos());
                case 4 -> filtrarEstado();
                case 5 -> actualizarEstado();
                case 6 -> editarTurno();
                case 7 -> eliminarTurno();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void registrar() {
        try {
            System.out.print("Nombre del cliente: ");
            String cliente = sc.nextLine();
            System.out.print("Servicio requerido: ");
            String servicio = sc.nextLine();
            Turno creado = facade.generarTurno(cliente, servicio);
            System.out.println("Turno generado: " + creado);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void llamarSiguiente() {
        Optional<Turno> siguiente = facade.llamarSiguienteTurno();
        if (siguiente.isPresent()) {
            System.out.println(">>> ATENDIENDO AHORA: " + siguiente.get());
        } else {
            System.out.println("No hay turnos pendientes en cola.");
        }
    }

    private void filtrarEstado() {
        EstadoTurno estado = pedirEstado();
        if (estado != null) {
            mostrarLista(facade.listarPorEstado(estado));
        }
    }

    private void actualizarEstado() {
        System.out.print("Código del turno (ej. T-001): ");
        String codigo = sc.nextLine();
        EstadoTurno estado = pedirEstado();
        if (estado != null) {
            boolean ok = facade.cambiarEstado(codigo, estado);
            System.out.println(ok ? "Estado actualizado." : "No se encontró el turno.");
        }
    }

    private void editarTurno() {
        System.out.print("Código del turno a editar (ej. T-001): ");
        String codigo = sc.nextLine();
        System.out.print("Nuevo cliente (Enter para mantener): ");
        String cliente = sc.nextLine();
        System.out.print("Nuevo servicio (Enter para mantener): ");
        String servicio = sc.nextLine();
        boolean ok = facade.editarDatosTurno(codigo, cliente, servicio);
        System.out.println(ok ? "Turno actualizado." : "No se encontró el turno.");
    }

    private void eliminarTurno() {
        System.out.print("Código del turno a eliminar (ej. T-001): ");
        String codigo = sc.nextLine();
        boolean ok = facade.eliminarTurno(codigo);
        System.out.println(ok ? "Turno eliminado." : "No se encontró el turno.");
    }

    private EstadoTurno pedirEstado() {
        System.out.println("Estados: 1. PENDIENTE | 2. EN_ATENCION | 3. ATENDIDO | 4. CANCELADO");
        System.out.print("Elija estado: ");
        return switch (sc.nextLine()) {
            case "1" -> EstadoTurno.PENDIENTE;
            case "2" -> EstadoTurno.EN_ATENCION;
            case "3" -> EstadoTurno.ATENDIDO;
            case "4" -> EstadoTurno.CANCELADO;
            default -> {
                System.out.println("Estado inválido.");
                yield null;
            }
        };
    }

    private void mostrarLista(List<Turno> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay registros para mostrar.");
            return;
        }
        System.out.println("---------------------------------------------------------------------------------");
        lista.forEach(System.out::println);
        System.out.println("---------------------------------------------------------------------------------");
    }
}
