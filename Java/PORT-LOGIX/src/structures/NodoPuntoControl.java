/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package structures;

/**
 *
 * @author HP
 */

/**
 * Clase que representa el nodo para la lista circular de inspección.
 * Guarda la información de cada punto de control del puerto.
 */
public class NodoPuntoControl {
    private String nombrePunto;     // Nombre del lugar (ej. "Muelle A", "Puerta 1")
    private String estadoSeguridad; // Estado actual (ej. "Despejado", "Alerta")
    private NodoPuntoControl siguiente; 
    /**
     * Constructor para inicializar el nodo con sus datos esenciales.
     */
    public NodoPuntoControl(String nombrePunto, String estadoSeguridad) {
        this.nombrePunto = nombrePunto;
        this.estadoSeguridad = estadoSeguridad;
        this.siguiente = null; 
    }

    

    public String getNombrePunto() {
        return nombrePunto;
    }

    public void setNombrePunto(String nombrePunto) {
        this.nombrePunto = nombrePunto;
    }

    public String getEstadoSeguridad() {
        return estadoSeguridad;
    }

    public void setEstadoSeguridad(String estadoSeguridad) {
        this.estadoSeguridad = estadoSeguridad;
    }

    public NodoPuntoControl getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoPuntoControl siguiente) {
        this.siguiente = siguiente;
    }
}

