/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package structures;

import model.Contenedor;

public class GestionPuerto {

    private Contenedor[][] puerto = new Contenedor[6][6];

    private String[] codigosZona = new String[6];
    private String[] nombreZona = new String[6];

    private int cantidadZona = 0;

    public void asignarContenedor(Contenedor contenedor, int fila, int columna) {

        if (fila < 0 || fila >= 6 || columna < 0 || columna >= 6) {
            System.out.println("Posicion incorrecta");
            return;
        }

        if (puerto[fila][columna] == null) {
            puerto[fila][columna] = contenedor;
            System.out.println("Contenedor asignado correctamente");
        } else {
            System.out.println("El espacio esta ocupado");
        }
    }

    public void mostrarPuerto() {

        System.out.println("Puerto");

        for (int i = 0; i < puerto.length; i++) {

            for (int j = 0; j < puerto[i].length; j++) {

                if (puerto[i][j] == null) {
                    System.out.print("-\t");
                } else {
                    System.out.print(puerto[i][j].getCodigo() + "\t");
                }
            }

            System.out.println();
        }
    }

    public void actualizarContenedor(String codigo, int nuevoPeso) {

        boolean encontrado = false;

        for (int i = 0; i < puerto.length; i++) {

            for (int j = 0; j < puerto[i].length; j++) {

                if (puerto[i][j] != null) {

                    if (puerto[i][j].getCodigo().equalsIgnoreCase(codigo)) {

                        puerto[i][j].setPeso(nuevoPeso);
                        encontrado = true;

                        System.out.println("Contenedor encontrado");
                    }
                }
            }
        }

        if (encontrado == false) {
            System.out.println("Contenedor no encontrado");
        }
    }

    public void eliminarContenedor(String codigo) {

        boolean encontrado = false;

        for (int i = 0; i < puerto.length; i++) {

            for (int j = 0; j < puerto[i].length; j++) {

                if (puerto[i][j] != null) {

                    if (puerto[i][j].getCodigo().equalsIgnoreCase(codigo)) {

                        puerto[i][j] = null;
                        encontrado = true;

                        System.out.println("Contenedor eliminado");
                    }
                }
            }
        }

        if (encontrado == false) {
            System.out.println("Contenedor no encontrado");
        }
    }
 //*Esta es la matriz transpuesta
    public void mostrarTranspuesta() {

        Contenedor[][] transpuesta = new Contenedor[6][6]; 

        for (int i = 0; i < puerto.length; i++) {

            for (int j = 0; j < puerto[i].length; j++) {

                transpuesta[j][i] = puerto[i][j];
            }
        }
        System.out.print("Matriz transpuesta");
    for(int i=0; i<transpuesta.length;i++){
        for(int j=0; j<transpuesta[i].length;j++){
            if(transpuesta[i][j]==null){
                System.out.print("-\t");
            }else{
               System.out.print(transpuesta[i][j].getCodigo() + "-\t");
            }
        }
        System.out.println();
    }
    }
    public void contarEspacios(){
        int ocupado=0;
        int vacio=0;
        for(int i=0; i<puerto.length;i++){
            for(int j=0; j<puerto[i].length;j++){
                if(puerto[i][j]==null){
                    vacio++;
                }else{
                   ocupado ++;
                }
            }
            
        }
        System.out.println("Espacios ocupados: " +ocupado);
        System.out.println("Espacios vacios: " + vacio);
    }
    public void mostrarZonasPocoDensas(){
        System.out.println("\nZonas poco densas");
        for(int i=0; i<puerto.length;i++){
           int ocupado=0;
           for(int j=0; j<puerto[i].length;j++){
            if(puerto[i][j] !=null){
                ocupado++;
            }
        }
           if(ocupado<3){
               System.out.println("Fila" + i +"Tiene poca densidad. Ocuapado" +  ocupado);
           }
        }
    }
    public void registrarZona(String codigo, String nombre){
        if(cantidadZona<codigosZona.length){
            codigosZona[cantidadZona]=codigo;
        nombreZona[cantidadZona]=nombre;
      cantidadZona++;
      System.out.println("Zona registrada.");
        }else{
            System.out.println("No hay espacios para mas zonas");
        }
    }
public void mostrarZona(){
    System.out.print("\nZona");
    for(int i=0; i<cantidadZona;i++){
        System.out.println(codigosZona[i] + " - " + nombreZona[i]);
    }
}
public void actualizarZona(String codigo, String nuevoNombre){
    boolean encontrado=false;
    for(int i=0; i<cantidadZona;i++){
        if(codigosZona[i].equalsIgnoreCase(codigo)){
            nombreZona[i]=nuevoNombre;        
        encontrado=true;            
        System.out.println("Zona actualizada");
     break;
        }
    }
if(encontrado==false){
    System.out.println("Zona no encontrada.");
}
}
public void eliminarZona(String codigo) {
    boolean encontrado = false;
    for (int i = 0; i < cantidadZona; i++) {
        if (codigosZona[i].equalsIgnoreCase(codigo)) {
            for (int j = i; j < cantidadZona - 1; j++) {
                codigosZona[j] = codigosZona[j + 1];
                nombreZona[j] = nombreZona[j + 1];
            }
            codigosZona[cantidadZona - 1] = null;
            nombreZona[cantidadZona - 1] = null;
            cantidadZona--;
            encontrado = true;
            System.out.println("Zona eliminada correctamente.");
            break;
        }
    }
    if (!encontrado) {
        System.out.println("Zona no encontrada.");
    }
}
}

