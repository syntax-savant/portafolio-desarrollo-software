
package structures;
import model.AgenteAduanero;

public class ArbolAVL {
    private NodoAVL raiz;

    private int altura(NodoAVL N) {
        if (N == null) return 0;
        return N.altura;
    }

    private int max(int a, int b) {
        return (a > b) ? a : b;
    }

    private int obtenerBalance(NodoAVL N) {
        if (N == null) return 0;
        return altura(N.izquierdo) - altura(N.derecho);
    }

    // Rotación Simple Derecha
    private NodoAVL rotacionDerecha(NodoAVL y) {
        NodoAVL x = y.izquierdo;
        NodoAVL T2 = x.derecho;

        x.derecho = y;
        y.izquierdo = T2;

        y.altura = max(altura(y.izquierdo), altura(y.derecho)) + 1;
        x.altura = max(altura(x.izquierdo), altura(x.derecho)) + 1;

        return x;
    }

    // Rotación Simple Izquierda
    private NodoAVL rotacionIzquierda(NodoAVL x) {
        NodoAVL y = x.derecho;
        NodoAVL T2 = y.izquierdo;

        y.izquierdo = x;
        x.derecho = T2;

        x.altura = max(altura(x.izquierdo), altura(x.derecho)) + 1;
        y.altura = max(altura(y.izquierdo), altura(y.derecho)) + 1;

        return y;
    }

    public void insertar(AgenteAduanero agente) {
        raiz = insertarRecursivo(raiz, agente);
    }

    private NodoAVL insertarRecursivo(NodoAVL nodo, AgenteAduanero agente) {
        if (nodo == null) return new NodoAVL(agente);

        if (agente.getDniRuc().compareTo(nodo.agente.getDniRuc()) < 0)
            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, agente);
        else if (agente.getDniRuc().compareTo(nodo.agente.getDniRuc()) > 0)
            nodo.derecho = insertarRecursivo(nodo.derecho, agente);
        else return nodo;

        nodo.altura = 1 + max(altura(nodo.izquierdo), altura(nodo.derecho));
        int balance = obtenerBalance(nodo);

        // Caso Simple Izquierda
        if (balance > 1 && agente.getDniRuc().compareTo(nodo.izquierdo.agente.getDniRuc()) < 0)
            return rotacionDerecha(nodo);

        // Caso Simple Derecha
        if (balance < -1 && agente.getDniRuc().compareTo(nodo.derecho.agente.getDniRuc()) > 0)
            return rotacionIzquierda(nodo);

        // Caso Doble Izquierda-Derecha
        if (balance > 1 && agente.getDniRuc().compareTo(nodo.izquierdo.agente.getDniRuc()) > 0) {
            nodo.izquierdo = rotacionIzquierda(nodo.izquierdo);
            return rotacionDerecha(nodo);
        }

        // Caso Doble Derecha-Izquierda
        if (balance < -1 && agente.getDniRuc().compareTo(nodo.derecho.agente.getDniRuc()) < 0) {
            nodo.derecho = rotacionDerecha(nodo.derecho);
            return rotacionIzquierda(nodo);
        }

        return nodo;
    }
    public void mostrarArbol() {
        if (raiz == null) {
            System.out.println("El índice de agentes está vacío.");
            return;
        }
        System.out.println("\n--- ÍNDICE DE AGENTES ---");
        recorridoInordenAVL(raiz);
        System.out.println("-----------------------------------------");
    }

    private void recorridoInordenAVL(NodoAVL nodo) {
        if (nodo != null) {
            recorridoInordenAVL(nodo.izquierdo);
            System.out.println("DNI/RUC: " + nodo.agente.getDniRuc() + " | Nombre: " + nodo.agente.getNombre() + " | Altura: " + nodo.altura);
            recorridoInordenAVL(nodo.derecho);
        }
    }
}
