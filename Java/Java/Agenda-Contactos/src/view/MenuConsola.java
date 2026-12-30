/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import model.CategoriaContacto;
import model.Contacto;
import service.AgendaFacade;
import Strategy.BusquedaPorCategoria;
import Strategy.BusquedaPorNombre;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author HP
 */
public class MenuConsola {
     private final AgendaFacade facade;
    private final Scanner sc;

    public MenuConsola(AgendaFacade facade) {
        this.facade = facade;
        this.sc = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n========= AGENDA DE CONTACTOS =========");
            System.out.println("1. Registrar nuevo contacto");
            System.out.println("2. Listar todos los contactos");
            System.out.println("3. Buscar contacto por nombre");
            System.out.println("4. Filtrar por categoria");
            System.out.println("5. Ver contactos favoritos");
            System.out.println("6. Marcar / Desmarcar favorito");
            System.out.println("7. Editar contacto");
            System.out.println("8. Eliminar contacto");
            System.out.println("9. Ver resumen estadistico (Cursor SQL)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1: registrar(); break;
                case 2: mostrarLista(facade.listarTodos()); break;
                case 3: buscarPorNombre(); break;
                case 4: filtrarPorCategoria(); break;
                case 5: mostrarLista(facade.listarFavoritos()); break;
                case 6: cambiarFavorito(); break;
                case 7: editar(); break;
                case 8: eliminar(); break;
                case 9: mostrarResumen(); break;
                case 0: System.out.println("Cerrando agenda..."); break;
                default: System.out.println("Opcion invalida."); break;
            }
        } while (opcion != 0);
    }

    private void registrar() {
        try {
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Apellido: ");
            String apellido = sc.nextLine();
            System.out.print("Telefono: ");
            String telefono = sc.nextLine();
            System.out.print("Correo (opcional): ");
            String correo = sc.nextLine();
            CategoriaContacto cat = pedirCategoria();
            if (cat != null) {
                Contacto creado = facade.registrarContacto(nombre, apellido, telefono, correo, cat);
                System.out.println("Contacto guardado: " + creado);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void buscarPorNombre() {
        System.out.print("Ingrese nombre o apellido: ");
        String texto = sc.nextLine();
        mostrarLista(facade.ejecutarBusqueda(new BusquedaPorNombre(), texto));
    }

    private void filtrarPorCategoria() {
        CategoriaContacto cat = pedirCategoria();
        if (cat != null) {
            mostrarLista(facade.ejecutarBusqueda(new BusquedaPorCategoria(), cat.name()));
        }
    }

    private void cambiarFavorito() {
        try {
            System.out.print("ID del contacto: ");
            int id = Integer.parseInt(sc.nextLine());
            boolean ok = facade.alternarFavorito(id);
            System.out.println(ok ? "Estado de favorito actualizado." : "No se encontro el ID.");
        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar un numero valido.");
        }
    }

    private void editar() {
        try {
            System.out.print("ID del contacto a editar: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("Nuevo nombre (Enter para mantener): ");
            String nombre = sc.nextLine();
            System.out.print("Nuevo apellido (Enter para mantener): ");
            String apellido = sc.nextLine();
            System.out.print("Nuevo telefono (Enter para mantener): ");
            String telefono = sc.nextLine();
            System.out.print("Nuevo correo (Enter para mantener): ");
            String correo = sc.nextLine();
            System.out.print("Desea cambiar categoria? (S/N): ");
            CategoriaContacto cat = sc.nextLine().equalsIgnoreCase("S") ? pedirCategoria() : null;

            boolean ok = facade.editarContacto(id, nombre, apellido, telefono, correo, cat);
            System.out.println(ok ? "Contacto actualizado." : "No se encontro el ID.");
        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar un numero valido.");
        }
    }

    private void eliminar() {
        try {
            System.out.print("ID del contacto a eliminar: ");
            int id = Integer.parseInt(sc.nextLine());
            boolean ok = facade.eliminarContacto(id);
            System.out.println(ok ? "Contacto eliminado." : "No se encontro el ID.");
        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar un numero valido.");
        }
    }

    private void mostrarResumen() {
        System.out.println("----------------- RESUMEN POR CATEGORIA -----------------");
        for (String linea : facade.obtenerResumenPorCategoria()) {
            System.out.println(linea);
        }
        System.out.println("---------------------------------------------------------");
    }

    private CategoriaContacto pedirCategoria() {
        System.out.println("Categorias: 1. PERSONAL | 2. TRABAJO | 3. ESTUDIO | 4. FAMILIA");
        System.out.print("Elija categoria: ");
        switch (sc.nextLine()) {
            case "1": return CategoriaContacto.PERSONAL;
            case "2": return CategoriaContacto.TRABAJO;
            case "3": return CategoriaContacto.ESTUDIO;
            case "4": return CategoriaContacto.FAMILIA;
            default:
                System.out.println("Categoria invalida.");
                return null;
        }
    }

    private void mostrarLista(List<Contacto> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay contactos para mostrar.");
            return;
        }
        System.out.println("---------------------------------------------------------------------------------------------------");
        for (Contacto c : lista) {
            System.out.println(c);
        }
        System.out.println("---------------------------------------------------------------------------------------------------");
    }
}
