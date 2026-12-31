/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import java.util.List;
import java.util.Scanner;
import model.CategoriaLibro;
import model.Libro;
import model.Prestamo;
import service.BibliotecaFacade;
/**
 *
 * @author HP
 */
public class MenuConsola {
     private final BibliotecaFacade facade;
    private final Scanner sc;

    public MenuConsola(BibliotecaFacade facade) {
        this.facade = facade;
        this.sc = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n========= SISTEMA DE GESTION DE BIBLIOTECA =========");
            System.out.println("1. Registrar nuevo libro");
            System.out.println("2. Listar catalogo de libros");
            System.out.println("3. Buscar libro por titulo");
            System.out.println("4. Actualizar stock de libro");
            System.out.println("5. Eliminar libro");
            System.out.println("6. Registrar prestamo de libro");
            System.out.println("7. Registrar devolucion de libro");
            System.out.println("8. Listar todos los prestamos");
            System.out.println("9. Listar prestamos activos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1: registrarLibro(); break;
                case 2: mostrarLibros(facade.listarLibros()); break;
                case 3: buscarLibro(); break;
                case 4: actualizarStock(); break;
                case 5: eliminarLibro(); break;
                case 6: registrarPrestamo(); break;
                case 7: devolverLibro(); break;
                case 8: mostrarPrestamos(facade.listarPrestamos()); break;
                case 9: mostrarPrestamos(facade.listarPrestamosActivos()); break;
                case 0: System.out.println("Cerrando sistema de biblioteca..."); break;
                default: System.out.println("Opcion invalida."); break;
            }
        } while (opcion != 0);
    }

    private void registrarLibro() {
        try {
            System.out.print("ISBN: ");
            String isbn = sc.nextLine();
            System.out.print("Titulo: ");
            String titulo = sc.nextLine();
            System.out.print("Autor: ");
            String autor = sc.nextLine();
            CategoriaLibro cat = pedirCategoria();
            if (cat == null) return;
            System.out.print("Stock inicial: ");
            int stock = Integer.parseInt(sc.nextLine());

            Libro creado = facade.registrarLibro(isbn, titulo, autor, cat, stock);
            System.out.println("Libro registrado: " + creado);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void buscarLibro() {
        System.out.print("Ingrese titulo a buscar: ");
        String texto = sc.nextLine();
        mostrarLibros(facade.buscarLibrosPorTitulo(texto));
    }

    private void actualizarStock() {
        try {
            System.out.print("ID del libro: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("Nuevo stock: ");
            int stock = Integer.parseInt(sc.nextLine());
            boolean ok = facade.actualizarStockLibro(id, stock);
            System.out.println(ok ? "Stock actualizado." : "No se encontro el ID.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void eliminarLibro() {
        try {
            System.out.print("ID del libro a eliminar: ");
            int id = Integer.parseInt(sc.nextLine());
            boolean ok = facade.eliminarLibro(id);
            System.out.println(ok ? "Libro eliminado." : "No se encontro el ID.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void registrarPrestamo() {
        try {
            System.out.print("ID del libro a prestar: ");
            int idLibro = Integer.parseInt(sc.nextLine());
            System.out.print("Nombre del lector: ");
            String lector = sc.nextLine();
            System.out.print("Dias de prestamo: ");
            int dias = Integer.parseInt(sc.nextLine());

            Prestamo creado = facade.registrarPrestamo(idLibro, lector, dias);
            System.out.println("Prestamo registrado: " + creado);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void devolverLibro() {
        System.out.print("Codigo del prestamo (ej. PR-001): ");
        String codigo = sc.nextLine();
        boolean ok = facade.devolverLibro(codigo);
        System.out.println(ok ? "Devolucion registrada y stock restaurado." : "No se encontro el prestamo activo.");
    }

    private CategoriaLibro pedirCategoria() {
        System.out.println("Categorias: 1. PROGRAMACION | 2. LITERATURA | 3. CIENCIA | 4. HISTORIA | 5. OTROS");
        System.out.print("Elija categoria: ");
        switch (sc.nextLine()) {
            case "1": return CategoriaLibro.PROGRAMACION;
            case "2": return CategoriaLibro.LITERATURA;
            case "3": return CategoriaLibro.CIENCIA;
            case "4": return CategoriaLibro.HISTORIA;
            case "5": return CategoriaLibro.OTROS;
            default:
                System.out.println("Categoria invalida.");
                return null;
        }
    }

    private void mostrarLibros(List<Libro> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay libros para mostrar.");
            return;
        }
        System.out.println("---------------------------------------------------------------------------------------------------------");
        for (Libro l : lista) {
            System.out.println(l);
        }
        System.out.println("---------------------------------------------------------------------------------------------------------");
    }

    private void mostrarPrestamos(List<Prestamo> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay prestamos para mostrar.");
            return;
        }
        System.out.println("---------------------------------------------------------------------------------------------------------");
        for (Prestamo p : lista) {
            System.out.println(p);
        }
        System.out.println("---------------------------------------------------------------------------------------------------------");
    } 
}
