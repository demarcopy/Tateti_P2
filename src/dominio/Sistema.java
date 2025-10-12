package dominio;

import java.util.ArrayList;

public class Sistema {
    private final ArrayList<String> registroJugadores;
    
    
    public Sistema() {
        registroJugadores = new ArrayList<>();
    }
    
    public void ordenarListaRegistroJugadores(){
        //Logica para ordenar jugadores
    }
    
    public ArrayList<String> getListaJugadores(){
        return this.registroJugadores;
    }
    
    public void registrarJugador(String unJugador){
        registroJugadores.add(unJugador);
    }
}
