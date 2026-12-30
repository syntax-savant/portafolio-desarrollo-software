package com.turnos.model;

public class Turno {
    private int id;
    private String codigo;
    private Cliente cliente;
    private String estado;

    public Turno(String codigo, Cliente cliente) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.estado = "PENDIENTE";
    }

    public Turno(int id, String codigo, Cliente cliente, String estado) {
        this.id = id;
        this.codigo = codigo;
        this.cliente = cliente;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "[" + codigo + "] " + cliente.getNombre() + " (DNI: " + cliente.getDni() + ") -> " + estado;
    }
}
