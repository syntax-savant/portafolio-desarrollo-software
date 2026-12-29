
package structures;
import model.Contenedor;

public class ArbolCatalogoABB {
    private NodoABB raiz;

    public void insertar(Contenedor c) {
        raiz = insertarRec(raiz, c);
    }

    private NodoABB insertarRec(NodoABB nodo, Contenedor c) {
        if (nodo == null) return new NodoABB(c);
        // Compara por código de contenedor (String)
        if (c.getCodigo().compareTo(nodo.contenedor.getCodigo()) < 0)
            nodo.izquierdo = insertarRec(nodo.izquierdo, c);
        else if (c.getCodigo().compareTo(nodo.contenedor.getCodigo()) > 0)
            nodo.derecho = insertarRec(nodo.derecho, c);
        return nodo;
    }

    public void eliminar(String codigo) {
        raiz = eliminarRec(raiz, codigo);
    }

    private NodoABB eliminarRec(NodoABB nodo, String codigo) {
        if (nodo == null) return null;

        if (codigo.compareTo(nodo.contenedor.getCodigo()) < 0)
            nodo.izquierdo = eliminarRec(nodo.izquierdo, codigo);
        else if (codigo.compareTo(nodo.contenedor.getCodigo()) > 0)
            nodo.derecho = eliminarRec(nodo.derecho, codigo);
        else {
            // Caso 1 y 2: Un hijo o sin hijos (hoja)
            if (nodo.izquierdo == null) return nodo.derecho;
            else if (nodo.derecho == null) return nodo.izquierdo;

            // Caso 3: Dos hijos. Buscar sucesor (el menor del subárbol derecho)
            nodo.contenedor = valorMinimo(nodo.derecho);
            nodo.derecho = eliminarRec(nodo.derecho, nodo.contenedor.getCodigo());
        }
        return nodo;
    }

    private Contenedor valorMinimo(NodoABB nodo) {
        Contenedor min = nodo.contenedor;
        while (nodo.izquierdo != null) {
            min = nodo.izquierdo.contenedor;
            nodo = nodo.izquierdo;
        }
        return min;
    }
    public void mostrarInorden() {
        if (raiz == null) {
            System.out.println("El catálogo de contenedores está vacío.");
            return;
        }
        System.out.println("\n--- CATÁLOGO GENERAL (ABB - INORDEN) ---");
        recorridoInordenABB(raiz);
        System.out.println("----------------------------------------");
    }

    private void recorridoInordenABB(NodoABB nodo) {
        if (nodo != null) {
            recorridoInordenABB(nodo.izquierdo);
            // Asumiendo que nodo.contenedor tiene getCodigo() y getPeso()
            System.out.println("Contenedor: " + nodo.contenedor.getCodigo() + " | Peso: " + nodo.contenedor.getPeso() + " kg");
            recorridoInordenABB(nodo.derecho);
        }
    }
}
