
package dominio;

import java.util.ArrayList;
import java.util.Scanner;


public class Partida {
    private final ArrayList<Jugador> jugadoresPartida; 
    private boolean partidaActiva = false;
    
    Scanner in = new Scanner(System.in);
    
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
    
    public void empiezaJuego(Jugador jugadorUno, Jugador jugadorDos){
        System.out.println("Comenzando partida....");
        System.out.println("Ingrese la accion a realizar: ");
        String accion = in.nextLine();
        Tablero tab = new Tablero();
        
        this.setPartidaActiva();
        
        while(this.getPartidaActiva()){
               
            switch (accion.toUpperCase()) {
                
            case "X":
                System.out.println("Fin del juego - Pierde");
                //Metodo en Partida que controle esto

                this.setPartidaActiva();
                break;
            case "H":
                System.out.println("Brinda ayuda");
                //Metodo en Partida que controle esto            
                break;

            case "B":
                System.out.println("Bordes en los titulos");
                //Metodo en Partida que controle esto  
                tab.setBordes(true);
                tab.mostrarTablero();
                
                break;

            case "N":
                System.out.println("Sin bordes en los titulos");
                //Metodo en Partida que controle esto      
                tab.setBordes(false);
                tab.mostrarTablero();

                 break;

            case "T":
                System.out.println("Confirmacion y empate");
                //Metodo en Partida que controle esto    
                this.setPartidaActiva();
                break;

            default:
                //Validar jugada           
                if(this.jugadaValida(accion)){
                    //Logica de jugada
                    
                    //Cambio de jugador.
                System.out.println("Ingrese una nueva jugada:");
                
                }else{
                System.out.println("Ingrese una jugada valida:");

                }
            } 

            accion = in.nextLine();
       
        if(!this.getPartidaActiva()){
            //La logica del juego terminado iria aca- ganadores etc.
            System.out.println("Juego terminado, el ganador es x");
        }  
            
            
            
        }
        
                

         

        
    }
            
    
}
