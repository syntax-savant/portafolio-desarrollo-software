/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package structures;

/**
 * @author HP
 */
public class NodoContenedorPila {
    // 1. ATRIBUTOS PRIVADOS: Las variables de cada contenedor en la pila
    private String codigo;
    private int peso;
    private NodoContenedorPila siguiente; // Apunta al contenedor que estará abajo en el silo

    // 2. CONSTRUCTOR: Inicializa el nodo con los valores enviados
    public NodoContenedorPila(String codigo, int peso) {
        this.codigo = codigo;
        this.peso = peso;
        this.siguiente = null; // Al iniciar, no tiene a nadie abajo
    }

    // 3. MÉTODOS GETTERS Y SETTERS: Permiten que PilaBloqueCarga acceda a los datos privados
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public NodoContenedorPila getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoContenedorPila siguiente) {
        this.siguiente = siguiente;
    }
}

