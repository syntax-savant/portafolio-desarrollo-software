/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author HP
 */
public class InventarioCarga {
    private String codigo;
    private String descripcion;
    public InventarioCarga(String codigo, String descripcion){
     this.codigo=codigo;
     this.descripcion=descripcion;
    }
    public String getCodigo(){
        return codigo;
    }
    public String getDescripcion(){
        return descripcion;
    }
    public void setCodigo(String codigo){
        this.codigo=codigo;
    }
    public void setEstado(String descripcion){
        this.descripcion=descripcion;
    }

@Override
public String toString(){
    return codigo + " - " +descripcion;
}
}
