
package model;

public class Buque {

    private String codigo;
    private String nombre;
    private String paisOrigen;
    private int capacidad;

    public Buque(String codigo, String nombre, String paisOrigen, int capacidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.paisOrigen = paisOrigen;
        this.capacidad = capacidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " - " + paisOrigen + " - " + capacidad;
    }
}
