/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package structures;

/**
 * @author HP
 */
public class NodoCamion {
    private String idCamion;    // Placa o código identificador del camión
    private String tipoCarga;   // Puede ser "PERECIBLE", "PELIGROSA" o "ESTANDAR"
    private NodoCamion siguiente; // Apunta al camión que está detrás en la fila

    // Constructor para inicializar el camión
    public NodoCamion(String idCamion, String tipoCarga) {
        this.idCamion = idCamion;
        this.tipoCarga = tipoCarga;
        this.siguiente = null;
    }

    // Getters y Setters
    public String getIdCamion() {
        return idCamion;
    }

    public void setIdCamion(String idCamion) {
        this.idCamion = idCamion;
    }

    public String getTipoCarga() {
        return tipoCarga;
    }

    public void setTipoCarga(String tipoCarga) {
        this.tipoCarga = tipoCarga;
    }

    public NodoCamion getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoCamion siguiente) {
        this.siguiente = siguiente;
    }
}

