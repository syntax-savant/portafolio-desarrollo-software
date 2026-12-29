package structures;

public class ListaContenedor {

    private NodoContenedor cabeza;

    public void insertarInicio(String codigo, int peso) {
        NodoContenedor nuevo = new NodoContenedor(codigo, peso);
        nuevo.setSiguiente(cabeza);
        cabeza = nuevo;
    }

    public void insertarFinal(String codigo, int peso) {
        NodoContenedor nuevo = new NodoContenedor(codigo, peso);
        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }
        NodoContenedor aux = cabeza;
        while (aux.getSiguiente() != null) {
            aux = aux.getSiguiente();
        }
        aux.setSiguiente(nuevo);
    }

    public NodoContenedor buscar(String codigo) {
        NodoContenedor aux = cabeza;
        while (aux != null) {
            if (aux.getCodigo().equalsIgnoreCase(codigo)) {
                return aux;
            }
            aux = aux.getSiguiente();
        }
        return null;
    }

    public void ordenarPorPeso() {
        if (cabeza == null || cabeza.getSiguiente() == null) {
            return;
        }
        boolean huboIntercambio;
        do {
            huboIntercambio = false;
            NodoContenedor actual = cabeza;
            while (actual.getSiguiente() != null) {
                if (actual.getPeso() > actual.getSiguiente().getPeso()) {
                    int tempPeso = actual.getPeso();
                    String tempCodigo = actual.getCodigo();

                    actual.setPeso(actual.getSiguiente().getPeso());
                    actual.setCodigo(actual.getSiguiente().getCodigo());

                    actual.getSiguiente().setPeso(tempPeso);
                    actual.getSiguiente().setCodigo(tempCodigo);

                    huboIntercambio = true;
                }
                actual = actual.getSiguiente();
            }
        } while (huboIntercambio);
        System.out.println("Lote ordenado por peso.");
    }

    public void mostrar() {
        if (cabeza == null) {
            System.out.println("El lote de contenedores está vacío.");
            return;
        }

        System.out.println("--- Lote Temporal de Contenedores ---");
        NodoContenedor actual = cabeza;
        int contador = 1;

        // Recorrido de punteros hasta el final de la lista
        while (actual != null) {
            System.out.println(contador + ". Código: " + actual.getCodigo() + " | Peso: " + actual.getPeso() + " kg");
            actual = actual.getSiguiente(); // Avanza al siguiente nodo
            contador++;
        }
        System.out.println("-------------------------------------");
    }
}
