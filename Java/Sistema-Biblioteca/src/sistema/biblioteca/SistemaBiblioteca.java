/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistema.biblioteca;
import repository.LibroRepository;
import repository.LibroRepositoryImpl;
import repository.PrestamoRepository;
import repository.PrestamoRepositoryImpl;
import service.BibliotecaFacade;
import view.MenuConsola;
/**
 *
 * @author HP
 */
public class SistemaBiblioteca {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         LibroRepository libroRepo = new LibroRepositoryImpl();
        PrestamoRepository prestamoRepo = new PrestamoRepositoryImpl();
        BibliotecaFacade facade = new BibliotecaFacade(libroRepo, prestamoRepo);
        MenuConsola menu = new MenuConsola(facade);
        menu.iniciar();
    }
    }
    

