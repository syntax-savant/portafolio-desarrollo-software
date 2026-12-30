/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package agendacontactos;
import repository.ContactoRepository;
import repository.ContactoRepositoryImpl;
import service.AgendaFacade;
import view.MenuConsola;
/**
 *
 * @author HP
 */
public class AgendaContactos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ContactoRepository repository = new ContactoRepositoryImpl();
        AgendaFacade facade = new AgendaFacade(repository);
        MenuConsola menu = new MenuConsola(facade);
        menu.iniciar();
    }
    
}