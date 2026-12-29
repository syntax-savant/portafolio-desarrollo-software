/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package structures;

/**
 *
 * @author HP
 */
public class NodoBuque {
    private String idBuque;
    private String nombre;
    private String paisOrigen;
    public NodoBuque siguiente;
    public NodoBuque anterior;
    public NodoBuque(String idBuque, String nombre, String paisOrigen){
        this.idBuque=idBuque;
        this.nombre=nombre;
        this.paisOrigen=paisOrigen;
        this.siguiente=null;
        this.anterior=null;
    }
    public String getIdBuque(){
        return idBuque;
    }
    public String getNombre(){
        return nombre;
    }
    public String getPaisOrigen(){
        return paisOrigen;
    }
    public NodoBuque getSiguiente(){
        return siguiente;
    }
    public NodoBuque getAnterior(){
        return anterior;
    }
    public void setIdBuque(String idBuque){
        this.idBuque=idBuque;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public void setPaisOrigen(String paisOrigen){
        this.paisOrigen=paisOrigen;
    }
    public void setSiguiente(NodoBuque siguiente){
        this.siguiente=siguiente;
    }
    public void setAnterior(NodoBuque anterior){
        this.anterior=anterior;
    }
}
