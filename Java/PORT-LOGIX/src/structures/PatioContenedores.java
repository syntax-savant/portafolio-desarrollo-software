package structures;
import model.Contenedor;

public class PatioContenedores {
    private Contenedor[][] patio;
    private String[] codigosBahia;
    private final int DIMENSION = 6;

    public PatioContenedores() {
        patio = new Contenedor[DIMENSION][DIMENSION];
        codigosBahia = new String[DIMENSION];
        for(int i = 0; i < DIMENSION; i++) {
            codigosBahia[i] = "BAHIA-00" + (i + 1); // Arreglo paralelo
        }
    }

    // Asignación directa en posiciones vacías
    public boolean ingresarContenedor(Contenedor c) {
        for (int i = 0; i < DIMENSION; i++) {
            for (int j = 0; j < DIMENSION; j++) {
                if (patio[i][j] == null) {
                    patio[i][j] = c;
                    System.out.println("Asignado en: Fila " + i + " Columna " + j);
                    return true;
                }
            }
        }
        return false; // Patio lleno
    }

    // Transposición de matriz para rotación de carga
    public void transponerPatio() {
        Contenedor[][] transpuesta = new Contenedor[DIMENSION][DIMENSION];
        for (int i = 0; i < DIMENSION; i++) {
            for (int j = 0; j < DIMENSION; j++) {
                transpuesta[j][i] = patio[i][j];
            }
        }
        patio = transpuesta;
        System.out.println("Patio transpuesto (rotado) exitosamente.");
    }
    public void mostrarPatio() {
        System.out.println("\n--- MAPA DEL PATIO DE CONTENEDORES ---");
        
        // Recorrido de la matriz bidimensional
        for (int i = 0; i < DIMENSION; i++) {
            // Imprime el nombre de la bahía desde el arreglo paralelo
            System.out.print(codigosBahia[i] + ":\t"); 
            
            for (int j = 0; j < DIMENSION; j++) {
                if (patio[i][j] == null) {
                    // Celda desocupada
                    System.out.print("[ Vacío ]\t");
                } else {
                    // Celda ocupada: extrae el código del contenedor
                    System.out.print("[" + patio[i][j].getCodigo() + "]\t");
                }
            }
            System.out.println(); // Salto de línea al terminar cada fila
        }
        System.out.println("--------------------------------------");
    }
}