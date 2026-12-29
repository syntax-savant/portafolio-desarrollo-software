
package structures;
import model.Contenedor;

public class NodoABB {
    Contenedor contenedor;
    NodoABB izquierdo, derecho;

    public NodoABB(Contenedor c) {
        this.contenedor = c;
        izquierdo = derecho = null;
    }
}