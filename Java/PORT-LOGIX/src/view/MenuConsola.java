
package view;

import java.util.Scanner;
import model.Contenedor;
import model.AgenteAduanero;
import structures.*;

public class MenuConsola {
    private Scanner scanner;
    
    // Unidades 1 a 4: Estructuras Globales
    private PatioContenedores patio;
    private ArbolCatalogoABB catalogoContenedores;
    private ArbolAVL indiceAgentes;
    private ListaDobleBuque historialBuques;
    private ListaContenedor loteCargaTemporal; 
    private ColaCamiones colaEspera;
    private PilaBloqueCarga siloDescarga;

    public MenuConsola() {
        scanner = new Scanner(System.in);
        patio = new PatioContenedores();
        catalogoContenedores = new ArbolCatalogoABB();
        indiceAgentes = new ArbolAVL();
        historialBuques = new ListaDobleBuque();
        loteCargaTemporal = new ListaContenedor();
        colaEspera = new ColaCamiones();
        siloDescarga = new PilaBloqueCarga();
    }

    public void iniciar() {
        int opcion = -1;
        do {
            System.out.println("\n=== SISTEMA INTEGRAL PORT-LOGIX ===");
            System.out.println("1. Gestión de Patio (Matriz 2D - U1)");
            System.out.println("2. Operaciones Marítimas (Listas - U2)");
            System.out.println("3. Logística Terrestre (Pilas y Colas - U3)");
            System.out.println("4. Catálogos y Búsquedas (Árboles - U4)");
            System.out.println("0. Salir");
            System.out.print("Seleccione un módulo: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1: gestionarPatio(); break;
                    case 2: gestionarMaritimo(); break;
                    case 3: gestionarTerrestre(); break;
                    case 4: gestionarCatalogos(); break;
                    case 0: System.out.println("Cerrando Port-Logix..."); break;
                    default: System.out.println("Opción fuera de rango.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un valor numérico entero válido.");
            }
        } while (opcion != 0);
    }

    private void gestionarPatio() {
        System.out.println("\n--- PATIO DE CONTENEDORES (U1) ---");
        System.out.println("1. Ingresar Contenedor al Patio");
        System.out.println("2. Transponer Patio (Rotar Matriz)");
        System.out.println("3. Mostrar Patio");
        System.out.print("Opción: ");
        
        try {
            int opc = Integer.parseInt(scanner.nextLine());
            switch (opc) {
                case 1:
                    System.out.print("Código del contenedor: ");
                    String codigo = scanner.nextLine();
                    System.out.print("Peso (kg): ");
                    int peso = Integer.parseInt(scanner.nextLine());
                    Contenedor c = new Contenedor(codigo, peso);
                    if (patio.ingresarContenedor(c)) {
                        catalogoContenedores.insertar(c);
                    }
                    break;
                case 2:
                    patio.transponerPatio();
                    break;
                case 3:
                    patio.mostrarPatio();
                    System.out.println("Función de mostrar patio en desarrollo.");
                    break;
                default: System.out.println("Opción no válida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error de formato numérico.");
        }
    }

    private void gestionarMaritimo() {
        System.out.println("\n--- OPERACIONES MARÍTIMAS (U2) ---");
        System.out.println("1. Registrar Buque (Lista Doble)");
        System.out.println("2. Mostrar Historial de Buques");
        System.out.println("3. Agregar Contenedor a Lote Temporal (Lista Simple)");
        System.out.println("4. Mostrar Lote Temporal");
        System.out.println("5. Ordenar Lote Temporal por Peso");
        System.out.print("Opción: ");
        
        try {
            int opc = Integer.parseInt(scanner.nextLine());
            switch (opc) {
                case 1:
                    System.out.print("ID Buque: ");
                    String id = scanner.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("País de origen: ");
                    String pais = scanner.nextLine();
                    historialBuques.agregarBuque(id, nombre, pais);
                    System.out.println("Buque registrado en el historial.");
                    break;
                case 2:
                    historialBuques.mostrarSiguiente();
                    break;
                case 3:
                    System.out.print("Código del contenedor: ");
                    String codigo = scanner.nextLine();
                    System.out.print("Peso (kg): ");
                    int peso = Integer.parseInt(scanner.nextLine());
                    loteCargaTemporal.insertarFinal(codigo, peso);
                    System.out.println("Contenedor añadido al lote.");
                    break;
                case 4:
                    loteCargaTemporal.mostrar();
                    break;
                case 5:
                    loteCargaTemporal.ordenarPorPeso();
                    break;
                default: System.out.println("Opción no válida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error de formato numérico.");
        }
    }

    private void gestionarTerrestre() {
        System.out.println("\n--- LOGÍSTICA TERRESTRE (U3) ---");
        System.out.println("1. Apilar Contenedor en Silo (Grúa LIFO)");
        System.out.println("2. Retirar Contenedor de Silo (Pop)");
        System.out.println("3. Mostrar Silo de Descarga");
        System.out.println("4. Registrar Camión en Cola de Espera (Prioridad FIFO)");
        System.out.println("5. Mostrar Cola de Camiones");
        System.out.print("Opción: ");
        
        try {
            int opc = Integer.parseInt(scanner.nextLine());
            switch (opc) {
                case 1:
                    System.out.print("Código del contenedor a apilar: ");
                    String codigo = scanner.nextLine();
                    System.out.print("Peso (kg): ");
                    int peso = Integer.parseInt(scanner.nextLine());
                    siloDescarga.push(codigo, peso);
                    System.out.println("Contenedor apilado.");
                    break;
                case 2:
                    siloDescarga.pop();
                    System.out.println("Contenedor retirado del silo.");
                    break;
                case 3:
                    siloDescarga.mostrar();
                    System.out.println("Función de mostrar silo en desarrollo.");
                    break;
                case 4:
                    System.out.print("Placa del camión: ");
                    String placa = scanner.nextLine();
                    System.out.print("Tipo de carga (PERECIBLE / PELIGROSO / ESTANDAR): ");
                    String tipoCarga = scanner.nextLine();
                    colaEspera.enqueue(placa, tipoCarga);
                    System.out.println("Camión registrado.");
                    break;
                case 5:
                    colaEspera.mostrar();
                    System.out.println("Función de mostrar cola en desarrollo.");
                    break;
                default: System.out.println("Opción no válida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error de formato numérico.");
        }
    }

    private void gestionarCatalogos() {
        System.out.println("\n--- CATÁLOGOS E ÍNDICES (U4) ---");
        System.out.println("1. Eliminar Contenedor del Catálogo General (ABB)");
        System.out.println("2. Mostrar Catálogo General (Inorden)");
        System.out.println("3. Registrar Agente Aduanero (Árbol AVL)");
        System.out.println("4. Mostrar Índice de Agentes (Inorden)");
        System.out.print("Opción: ");
        
        try {
            int opc = Integer.parseInt(scanner.nextLine());
            switch (opc) {
                case 1:
                    System.out.print("Ingrese código alfanumérico a eliminar: ");
                    String codigo = scanner.nextLine();
                    catalogoContenedores.eliminar(codigo);
                    System.out.println("Proceso de eliminación ejecutado.");
                    break;
                case 2:
                    catalogoContenedores.mostrarInorden();
                    System.out.println("Función de mostrar ABB en desarrollo.");
                    break;
                case 3:
                    System.out.print("DNI/RUC del Agente: ");
                    String dni = scanner.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    indiceAgentes.insertar(new AgenteAduanero(dni, nombre));
                    System.out.println("Agente indexado.");
                    break;
                case 4:
                    indiceAgentes.mostrarArbol();
                    System.out.println("Función de mostrar AVL en desarrollo.");
                    break;
                default: System.out.println("Opción no válida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error de formato numérico.");
        }
    }
}
