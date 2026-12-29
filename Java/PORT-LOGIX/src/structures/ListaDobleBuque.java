
package structures;


public class ListaDobleBuque {
    private NodoBuque cabeza;
    private NodoBuque cola;

    public void agregarBuque(String id, String nombre, String paisOrigen) {
        NodoBuque nuevo = new NodoBuque(id, nombre, paisOrigen);

        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.siguiente = nuevo; // El antiguo final ahora apunta al nuevo
            nuevo.anterior = cola;  // El nuevo apunta hacia atrás al antiguo final
            cola = nuevo;           // El nuevo nodo se convierte en la nueva cola
        }
    }

    public void mostrarSiguiente() {
        System.out.println("Historial (De inicio a fin)");
        NodoBuque actual = cabeza;
        while (actual != null) {
            System.out.println("ID: " + actual.getIdBuque() + " | Nombre: " + actual.getNombre() + " | País: " + actual.getPaisOrigen());
            actual = actual.siguiente; // Avanza al siguiente nodo
        }
    }

    public void mostrarAnterior() {
        System.out.println("--- Historial (De fin a inicio) ---");
        NodoBuque actual = cola;
        while (actual != null) {
            System.out.println("ID: " + actual.getIdBuque() + " | Nombre: " + actual.getNombre() + " | País: " + actual.getPaisOrigen());
            actual = actual.anterior; // Retrocede al nodo anterior
        }
    }
}