/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/**
 *
 * @author HP
 */
public class Turno {
     private int idTurno;
    private String codigo;
    private String cliente;
    private String servicio;
    private EstadoTurno estado;
    private LocalDateTime fechaRegistro;

    public Turno() {
        this.estado = EstadoTurno.PENDIENTE;
    }

    public Turno(String codigo, String cliente, String servicio) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.servicio = servicio;
        this.estado = EstadoTurno.PENDIENTE;
    }

    public Turno(int idTurno, String codigo, String cliente, String servicio, EstadoTurno estado, LocalDateTime fechaRegistro) {
        this.idTurno = idTurno;
        this.codigo = codigo;
        this.cliente = cliente;
        this.servicio = servicio;
        this.estado = estado;
        this.fechaRegistro = fechaRegistro;
    }

    public int getIdTurno() { 
        return idTurno; 
    }
    public void setIdTurno(int idTurno) { 
        this.idTurno = idTurno; 
    }

    public String getCodigo() { 
        return codigo; 
    }
    public void setCodigo(String codigo) { 
        this.codigo = codigo; 
    }

    public String getCliente() { return cliente; 
    }
    public void setCliente(String cliente) {
        this.cliente = cliente; 
    }

    public String getServicio() { return servicio; 
    }
    public void setServicio(String servicio) { 
        this.servicio = servicio; 
    }

    public EstadoTurno getEstado() { return estado; 
    }
    public void setEstado(EstadoTurno estado) { this.estado = estado; 
    }

    public LocalDateTime getFechaRegistro() { 
        return fechaRegistro;
    }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { 
        this.fechaRegistro = fechaRegistro; 
    }

    @Override
    public String toString() {
        String fecha = (fechaRegistro != null)
                ? fechaRegistro.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
                : "Ahora";
        return String.format("[%s] %-20s | Servicio: %-15s | Estado: %-12s | %s",
                codigo, cliente, servicio, estado, fecha);
    }
}
