/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.time.LocalDateTime;
/**
 *
 * @author HP
 */
public class Prestamo {
    
private int idPrestamo;
    private String codigoPrestamo;
    private int idLibro;
    private String tituloLibro;
    private String lector;
    private LocalDateTime fechaPrestamo;
    private LocalDateTime fechaDevolucionEstimada;
    private EstadoPrestamo estado;

    public Prestamo() {
        this.estado = EstadoPrestamo.ACTIVO;
    }

    public Prestamo(String codigoPrestamo, int idLibro, String lector, LocalDateTime fechaDevolucionEstimada) {
        this.codigoPrestamo = codigoPrestamo;
        this.idLibro = idLibro;
        this.lector = lector;
        this.fechaPrestamo = LocalDateTime.now();
        this.fechaDevolucionEstimada = fechaDevolucionEstimada;
        this.estado = EstadoPrestamo.ACTIVO;
    }

    public int getIdPrestamo() { return idPrestamo; }
    public void setIdPrestamo(int idPrestamo) { this.idPrestamo = idPrestamo; }

    public String getCodigoPrestamo() { return codigoPrestamo; }
    public void setCodigoPrestamo(String codigoPrestamo) { this.codigoPrestamo = codigoPrestamo; }

    public int getIdLibro() { return idLibro; }
    public void setIdLibro(int idLibro) { this.idLibro = idLibro; }

    public String getTituloLibro() { return tituloLibro; }
    public void setTituloLibro(String tituloLibro) { this.tituloLibro = tituloLibro; }

    public String getLector() { return lector; }
    public void setLector(String lector) { this.lector = lector; }

    public LocalDateTime getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(LocalDateTime fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }

    public LocalDateTime getFechaDevolucionEstimada() { return fechaDevolucionEstimada; }
    public void setFechaDevolucionEstimada(LocalDateTime fechaDevolucionEstimada) { this.fechaDevolucionEstimada = fechaDevolucionEstimada; }

    public EstadoPrestamo getEstado() { return estado; }
    public void setEstado(EstadoPrestamo estado) { this.estado = estado; }

    @Override
    public String toString() {
        return String.format("[%s] Libro: %-25s | Lector: %-18s | Prestado: %s | Devolucion: %s | Estado: %s",
                codigoPrestamo, (tituloLibro != null ? tituloLibro : "ID " + idLibro),
                lector, fechaPrestamo, fechaDevolucionEstimada, estado);
    }
}
