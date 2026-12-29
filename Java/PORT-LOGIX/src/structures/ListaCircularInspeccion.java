/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package structures;

/**
 *
 * @author HP
 */
public class ListaCircularInspeccion {
    private NodoPuntoControl cabeza;
    private NodoPuntoControl ultimo;
public void insertarPunto(String nombrePunto, String estadoSeguridad){
    NodoPuntoControl nuevo= new NodoPuntoControl(nombrePunto, estadoSeguridad);
    if(cabeza==null){
        cabeza=nuevo;
        ultimo=nuevo;
        nuevo.setSiguiente(cabeza);
    }else{
        ultimo.setSiguiente(nuevo);
        ultimo=nuevo;
        ultimo.setSiguiente(cabeza);
    }
}
public void mostrarRutaCompleta(){
    if(cabeza==null){
        System.out.println("No hay puntos de control que se haya registrados");
      return;          
}
    NodoPuntoControl aux=cabeza;
    System.out.println("ruta circular de inspeccion");
    do{
        
    System.out.print(aux.getNombrePunto()+ aux.getEstadoSeguridad());
    aux=aux.getSiguiente();
}while(aux !=cabeza);
    System.out.println("Regresae a: " + cabeza.getNombrePunto());
    }
public void simularMonitoreoContinuo(int totalPasos){
    if(cabeza==null){
        System.out.println("No se puede iniciar el monitoreo. Registre el punto primero");
    return;
    }
   NodoPuntoControl actual=cabeza;
   for(int i=1; i<=totalPasos; i++){
       System.out.println("Paso #" + i + "Vigilando: " + actual.getNombrePunto() + "Estado: " + actual.getEstadoSeguridad());
   actual=actual.getSiguiente();
   }
}
}


