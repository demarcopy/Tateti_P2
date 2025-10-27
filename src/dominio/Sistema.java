// Trabajo desarrollado por: [Rodrigo Demarco(354653), Mauro López(364110)]
package dominio;

import java.util.ArrayList;
import java.util.Collections;

public class Sistema {
    private final ArrayList<Jugador> registroJugadores;
    
    
    public Sistema() {
        registroJugadores = new ArrayList<>();
    }
    
    public void ordenarListaRegistroJugadores(){
        Collections.sort(registroJugadores);
        int numero = 1;
        for(Jugador jugador: registroJugadores){
            jugador.setNumero(numero);
            numero++;
        }      
    }
    
    public ArrayList<Jugador> getListaJugadores(){
        return this.registroJugadores;
    }
    
    public void registrarJugador(Jugador unJugador){
        registroJugadores.add(unJugador);
        ordenarListaRegistroJugadores();
    }
    
    public void mostrarJugadoresMasVictorias() {
    // Crear una copia de la lista para no modificar el orden original
    ArrayList<Jugador> jugadoresOrdenados = new ArrayList<>(registroJugadores);
    // Ordenar por victorias en orden descendente
    jugadoresOrdenados.sort((j1, j2) -> Integer.compare(j2.getVictorias(), j1.getVictorias()));              
    System.out.println();
    System.out.println();
    System.out.println("=== Lista de jugadores con mas victorias ===");         
    if(jugadoresOrdenados.isEmpty()){
        System.out.println("No hay jugadores registrados");
    }else{

        for (Jugador j : jugadoresOrdenados) {
            System.out.println("Nombre: " + j.getNombre() +
                               " | Edad: " + j.getEdad() +
                               " | Número: " + j.getNumero() +
                               " | Victorias: " + j.getVictorias() +
                               " | Invicto: " + (j.getInvicto() ? "Sí" : "No"));
        }             
    }
    }

    public void mostrarJugadoresInvictos() {
    System.out.println();
    System.out.println();  
    System.out.println("=== Lista de jugadores invictos===");
        if(registroJugadores.isEmpty()){
            System.out.println("No hay jugadores registrados");        
        }else{
            for (Jugador j : registroJugadores) {
                if(j.getInvicto()){
                System.out.println("Nombre: " + j.getNombre() +
                                   " | Edad: " + j.getEdad() +
                                   " | Número: " + j.getNumero() +
                                   " | Victorias: " + j.getVictorias());
                }         
            }              
        }
    }    
}