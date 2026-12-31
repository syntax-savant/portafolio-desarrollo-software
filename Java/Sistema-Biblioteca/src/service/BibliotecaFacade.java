/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import model.CategoriaLibro;
import model.Libro;
import model.Prestamo;
import repository.LibroRepository;
import repository.PrestamoRepository;
/**
 *
 * @author HP
 */
public class BibliotecaFacade {
  private final LibroRepository libroRepo;
    private final PrestamoRepository prestamoRepo;

    public BibliotecaFacade(LibroRepository libroRepo, PrestamoRepository prestamoRepo) {
        this.libroRepo = libroRepo;
        this.prestamoRepo = prestamoRepo;
    }

    public Libro registrarLibro(String isbn, String titulo, String autor, CategoriaLibro categoria, int stock) {
        if (isbn == null || isbn.trim().isEmpty() || titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN y titulo son obligatorios.");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        if (libroRepo.buscarPorIsbn(isbn.trim()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un libro registrado con ese ISBN.");
        }
        Libro nuevo = new Libro(isbn.trim(), titulo.trim(), autor.trim(), categoria, stock);
        return libroRepo.guardar(nuevo);
    }

    public List<Libro> listarLibros() {
        return libroRepo.listarTodos();
    }

    public List<Libro> buscarLibrosPorTitulo(String titulo) {
        return libroRepo.buscarPorTitulo(titulo.trim());
    }

    public boolean actualizarStockLibro(int idLibro, int nuevoStock) {
        if (nuevoStock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        Optional<Libro> opt = libroRepo.buscarPorId(idLibro);
        if (opt.isPresent()) {
            Libro l = opt.get();
            l.setStockDisponible(nuevoStock);
            return libroRepo.actualizar(l);
        }
        return false;
    }

    public boolean eliminarLibro(int idLibro) {
        return libroRepo.eliminar(idLibro);
    }

    public Prestamo registrarPrestamo(int idLibro, String lector, int diasPrestamo) {
        if (lector == null || lector.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del lector es obligatorio.");
        }
        if (diasPrestamo <= 0) {
            throw new IllegalArgumentException("Los dias de prestamo deben ser mayores a cero.");
        }
        Optional<Libro> optLibro = libroRepo.buscarPorId(idLibro);
        if (!optLibro.isPresent()) {
            throw new IllegalArgumentException("No existe un libro con el ID ingresado.");
        }
        Libro libro = optLibro.get();
        if (libro.getStockDisponible() <= 0) {
            throw new IllegalArgumentException("No hay stock disponible para este libro.");
        }

        int siguiente = prestamoRepo.obtenerUltimoCorrelativo() + 1;
        String codigo = String.format("PR-%03d", siguiente);
        LocalDateTime fechaDevolucion = LocalDateTime.now().plusDays(diasPrestamo);

        Prestamo nuevo = new Prestamo(codigo, idLibro, lector.trim(), fechaDevolucion);
        nuevo.setTituloLibro(libro.getTitulo());
        return prestamoRepo.registrarPrestamo(nuevo);
    }

    public boolean devolverLibro(String codigoPrestamo) {
        return prestamoRepo.devolverPrestamo(codigoPrestamo.trim());
    }

    public List<Prestamo> listarPrestamos() {
        return prestamoRepo.listarTodos();
    }

    public List<Prestamo> listarPrestamosActivos() {
        return prestamoRepo.listarActivos();
    }  
    
}
