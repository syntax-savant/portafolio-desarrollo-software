package com.turnos;

import com.turnos.facade.TurnoFacade;
import com.turnos.model.Cliente;
import com.turnos.model.Turno;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TurnoFacade sistema = new TurnoFacade();
        Scanner sc = new Scanner(System.in);
        int op = -1;

        while (op != 0) {
            System.out.println("\n=== SISTEMA DE GESTIÓN DE TURNOS ===");
            System.out.println("1. Registrar Cliente");
            System.out.println("2. Listar Clientes");
            System.out.println("3. Buscar Cliente por DNI");
            System.out.println("4. Actualizar Cliente");
            System.out.println("5. Eliminar Cliente");
            System.out.println("6. Asignar Turno");
            System.out.println("7. Atender Siguiente en Cola");
            System.out.println("8. Cancelar Turno Pendiente");
            System.out.println("9. Ver Cola de Espera");
            System.out.println("10. Ver Historial Completo");
            System.out.println("11. Eliminar Turno");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            try {
                op = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                op = -1;
            }

            switch (op) {
                case 1 -> {
                    System.out.print("DNI: ");
                    String dni = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nom = sc.nextLine();
                    System.out.println(sistema.registrarCliente(dni, nom) ? "Cliente registrado." : "Error o DNI duplicado.");
                }
                case 2 -> {
                    List<Cliente> clientes = sistema.listarClientes();
                    if (clientes.isEmpty()) System.out.println("No hay clientes.");
                    else clientes.forEach(System.out::println);
                }
                case 3 -> {
                    System.out.print("DNI a buscar: ");
                    Cliente c = sistema.buscarCliente(sc.nextLine());
                    System.out.println(c != null ? c : "Cliente no encontrado.");
                }
                case 4 -> {
                    System.out.print("DNI: ");
                    String dni = sc.nextLine();
                    System.out.print("Nuevo Nombre: ");
                    String nom = sc.nextLine();
                    System.out.println(sistema.actualizarCliente(dni, nom) ? "Cliente actualizado." : "No encontrado.");
                }
                case 5 -> {
                    System.out.print("DNI: ");
                    System.out.println(sistema.eliminarCliente(sc.nextLine()) ? "Cliente eliminado." : "No encontrado.");
                }
                case 6 -> {
                    System.out.print("DNI Cliente: ");
                    Turno t = sistema.generarTurno(sc.nextLine());
                    System.out.println(t != null ? "Turno generado: " + t : "Cliente no registrado.");
                }
                case 7 -> {
                    Turno t = sistema.atenderSiguiente();
                    System.out.println(t != null ? "Atendido: " + t : "Cola de espera vacía.");
                }
                case 8 -> {
                    System.out.print("Código Turno (ej. T-001): ");
                    System.out.println(sistema.cancelarTurno(sc.nextLine()) ? "Turno cancelado." : "No encontrado o no está pendiente.");
                }
                case 9 -> {
                    List<Turno> cola = sistema.verColaEspera();
                    if (cola.isEmpty()) System.out.println("Cola vacía.");
                    else cola.forEach(System.out::println);
                }
                case 10 -> {
                    List<Turno> historial = sistema.verHistorial();
                    if (historial.isEmpty()) System.out.println("Sin historial.");
                    else historial.forEach(System.out::println);
                }
                case 11 -> {
                    System.out.print("Código Turno: ");
                    System.out.println(sistema.eliminarTurno(sc.nextLine()) ? "Turno eliminado." : "No encontrado.");
                }
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }
}
