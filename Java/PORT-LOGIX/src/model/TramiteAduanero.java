/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author HP
 */
public class TramiteAduanero {
    private String codigo;
    private String estado;
    public TramiteAduanero(String codigo, String estado){
        this.codigo=codigo;
        this.estado=estado;
    }
    public String getCodigo(){
        return codigo;
    }
    public String getEstado(){
        return estado;
    }
    public void setCodigo(String codigo){
        this.codigo=codigo;
    }
    public void setEstado(String estado){
        this.estado=estado;
    }
    @Override
    public String toString(){
        return codigo +" - "+ estado;
    }
}
