/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistematurnos;
import repository.TurnoRepository;
import repository.TurnoRepositoryImpl;
import  Service.TurnoFacade;
import view.MenuConsola;
/**
 *
 * @author HP
 */
public class SistemaTurnos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         TurnoRepository repository = new TurnoRepositoryImpl();
        TurnoFacade facade = new TurnoFacade(repository);
        MenuConsola menu = new MenuConsola(facade);
        menu.iniciar();
    }
    
}
