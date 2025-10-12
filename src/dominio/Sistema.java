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
}
