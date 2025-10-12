package dominio;

import java.util.ArrayList;
import java.util.Collections;

public class Sistema {
    private final ArrayList<String> registroJugadores;
    
    
    public Sistema() {
        registroJugadores = new ArrayList<>();
    }
    
    public void ordenarListaRegistroJugadores(){
        Collections.sort(registroJugadores);
    }
    
    public ArrayList<String> getListaJugadores(){
        return this.registroJugadores;
    }
    
    public void registrarJugador(String unJugador){
        registroJugadores.add(unJugador);
        ordenarListaRegistroJugadores();
    }
}
