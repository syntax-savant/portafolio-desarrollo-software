/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package structures;

/**
 *
 * @author HP
 */
public class NodoContenedor {
   private String codigo;
   private int peso;
   private NodoContenedor siguiente;
   public NodoContenedor(String codigo, int peso){
       this.codigo=codigo;
       this.peso=peso;
       this.siguiente=null;
   }
   public String getCodigo(){
       return codigo;
   }
   public int getPeso(){
       return peso;
       
   }
   public NodoContenedor getSiguiente(){
       return siguiente;
   }
   public void setCodigo( String codigo){
this.codigo=codigo;
   }
   public void setPeso(int peso){
       this.peso=peso;
   }
   public void setSiguiente(NodoContenedor siguiente){
       this.siguiente=siguiente;
   }
}
