
package structures;


public class PilaBloqueCarga {

    private NodoContenedorPila tope;

    public void push(String codigo, int peso) {
        NodoContenedorPila nuevo = new NodoContenedorPila(codigo, peso);
        if (tope != null) {
            nuevo.setSiguiente(tope);
        }
        tope = nuevo;
    }

    
    public NodoContenedorPila pop() {
        
        if (tope == null) {
            System.out.println("El silo de descarga está vacío.");
            return null; 
        }
        
        NodoContenedorPila aux = tope;
        tope = tope.getSiguiente();
        aux.setSiguiente(null);
        return aux;
    } 

    
    public NodoContenedorPila peek() {
        return tope;
    }
    
    public void mostrar() {
        if (tope == null) {
            System.out.println("El silo de descarga está vacío.");
            return;
        }
        System.out.println("\n--- SILO DE DESCARGA (TOP -> BOTTOM) ---");
        NodoContenedorPila actual = tope;
        while (actual != null) {
            
            System.out.println("[Contenedor: " + actual.getCodigo() + " | Peso: " + actual.getPeso() + " kg]");
            actual = actual.getSiguiente();
        }
        System.out.println("----------------------------------------");
    }
}
