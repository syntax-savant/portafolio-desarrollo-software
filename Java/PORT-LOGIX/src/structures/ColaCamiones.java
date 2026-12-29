
package structures;


public class ColaCamiones {
    private NodoCamion frente; // El primer camión de la fila (el próximo a ingresar)
    private NodoCamion fin;    // El último camión de la fila

    // Operación ENQUEUE: Insertar un camión en la fila respetando su prioridad
    public void enqueue(String idCamion, String tipoCarga) {
        NodoCamion nuevo = new NodoCamion(idCamion, tipoCarga);
        
        // Evaluamos si el camión entrante califica como prioritario
        boolean esPrioritario = tipoCarga.equalsIgnoreCase("PERECIBLE") || tipoCarga.equalsIgnoreCase("PELIGROSA");

        // CASO 1: Si la fila está totalmente vacía
        if (frente == null) {
            frente = nuevo;
            fin = nuevo;
            return;
        }

        // CASO 2: El camión es prioritario y el primero de la fila es "ESTANDAR"
        // Pasa directo al frente de toda la cola
        boolean frenteEsPrioritario = frente.getTipoCarga().equalsIgnoreCase("PERECIBLE") || frente.getTipoCarga().equalsIgnoreCase("PELIGROSA");
        if (esPrioritario && !frenteEsPrioritario) {
            nuevo.setSiguiente(frente);
            frente = nuevo;
            return;
        }

        // CASO 3: Insertar en medio (al final del bloque de prioritarios) o al final de la cola
        NodoCamion aux = frente;
        
        if (esPrioritario) {
            // Avanza buscando dónde terminan los otros camiones prioritarios
            while (aux.getSiguiente() != null) {
                boolean sigEsPrioritario = aux.getSiguiente().getTipoCarga().equalsIgnoreCase("PERECIBLE") || aux.getSiguiente().getTipoCarga().equalsIgnoreCase("PELIGROSA");
                if (!sigEsPrioritario) {
                    break; 
                }
                aux = aux.getSiguiente();
            }
        } else {
            // Si es un camión estándar (normal), camina directo hasta el último nodo de la fila
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
        }

        // Realizamos el enganche de los punteros en la posición hallada
        nuevo.setSiguiente(aux.getSiguiente());
        aux.setSiguiente(nuevo);

        // Si el nuevo nodo quedó al final de toda la cola, actualizamos el puntero 'fin'
        if (nuevo.getSiguiente() == null) {
            fin = nuevo;
        }
    }

    // Operación DEQUEUE: Atender y retirar al camión que está al frente de la fila
    public NodoCamion dequeue() {
        if (frente == null) {
            System.out.println("No hay camiones en la cola de espera.");
            return null;
        }
        
        NodoCamion aux = frente;
        frente = frente.getSiguiente(); // El segundo camión pasa al frente

        // Si al retirar el elemento la cola se quedó vacía, limpiamos el fin
        if (frente == null) {
            fin = null;
        }
        
        aux.setSiguiente(null); // Desconectamos el camión extraído
        return aux; // Retornamos el camión atendido
    }
    public void mostrar() {
        if (frente == null) {
            System.out.println("La cola de camiones está vacía.");
            return;
        }
        System.out.println("\n--- COLA DE CAMIONES (FRENTE -> FIN) ---");
        NodoCamion actual = frente;
        int turno = 1;
        while (actual != null) {
            // Asumiendo que tu nodo tiene getIdCamion() y getTipoCarga()
            System.out.println(turno + ". Placa: " + actual.getIdCamion() + " | Carga: " + actual.getTipoCarga());
            actual = actual.getSiguiente();
            turno++;
        }
        System.out.println("----------------------------------------");
    }
}


