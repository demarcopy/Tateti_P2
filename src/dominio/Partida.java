
package dominio;

import java.util.ArrayList;


public class Partida {
    private final ArrayList<Jugador> jugadoresPartida; 
    private boolean partidaActiva = false;
    
    
    public Partida(){
        jugadoresPartida = new ArrayList<>();    
    }
    
    
    public ArrayList<Jugador> getJugadoresPartida(){
        return this.jugadoresPartida;
    }
    
    public boolean getPartidaActiva(){
        return this.partidaActiva;
    }
    
    
    
    public void setJugadorPartida(Jugador unJugador){
        jugadoresPartida.add(unJugador);
    }
    
    public void setPartidaActiva(){
        this.partidaActiva = !partidaActiva;
    }
    
    public boolean jugadaValida(String unaJugada){
        boolean valido = false;
        if(unaJugada.length() == 3 ){
            valido = true;
        }
        return valido;
    }
    
    
    
}
