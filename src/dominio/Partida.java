
package dominio;

import java.util.ArrayList;
import java.util.Scanner;


public class Partida {
    private final ArrayList<Jugador> jugadoresPartida; 
    private boolean partidaActiva = false;
    private Jugador ganador;
    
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
    
    public void setJugadorGanador(Jugador jugadorGanador){
        this.ganador = jugadorGanador;
    }
    
    public Jugador getJugadorGanador(){
        return this.ganador;
    }
    
    public boolean jugadaValida(String unaJugada){
        boolean valido = false;
        char primero = unaJugada.charAt(0);
        char segundo = unaJugada.charAt(1);
        char tercero = unaJugada.charAt(2);

        if((unaJugada.length() == 3) &&(primero=='A'|| primero=='B'|| primero=='C')&&((segundo >= '1') && (segundo <= '6'))&&(tercero=='C'|| tercero=='D')){
            valido = true;
        }
        return valido;
    }
    
    public void empiezaJuego(Jugador jugadorUno, Jugador jugadorDos, Tablero t){
        
       // Tablero tab = new Tablero();
        Jugador j=jugadorUno;
        t.generarTablero();
        boolean alguienGano = false;
        this.setPartidaActiva();
        System.out.println("Comenzando partida....");
        
        while(this.getPartidaActiva()){
            
            System.out.println("\nJugador "+ j.getNombre() + " ingrese su comando:");
            String accion = in.nextLine();   
            switch (accion.toUpperCase()) {
                
            case "X":
                System.out.println("¿Desea rendirse? Si confirma el juego terminará y se dara por ganador al otro jugador. Ingrese: Si/No para confirmar");
                String confirmacionRendirse = in.nextLine();
                
                while(!this.confirmacionValidarInput(confirmacionRendirse)){
                    System.out.println("Confirmacion incorrecta: Debe indicar SI/NO");
                    confirmacionRendirse = in.nextLine();
                }
                if(this.confirmacionResultado(confirmacionRendirse)){
                    if(j == jugadorUno){
                        this.setJugadorGanador(jugadorDos);
                    }else{
                        this.setJugadorGanador(jugadorUno);
                    }                 
                    System.out.println("La partida termina. Resultado: Gana el jugador  " + this.getJugadorGanador().getNombre()); // Cambiar esto para mostrar el nombre del ganador.
                    this.setPartidaActiva();
                }else{
                    System.out.println("La partida continuará");          
                }  
                this.setPartidaActiva();
                break;
            case "H":
                System.out.println("Brinda ayuda");
                //Metodo en Partida que controle esto            
                break;

            case "B":
                System.out.println("Bordes en los titulos");
                //Metodo en Partida que controle esto  
                t.setBordes(true);
                t.mostrarTablero(t.getBordes());
                
                break;

            case "N":
                System.out.println("Sin bordes en los titulos");
                //Metodo en Partida que controle esto      
                t.setBordes(false);
                t.mostrarTablero(t.getBordes());

                 break;

            case "T":
                System.out.println("¿Desea finalizar la partida de mutuo acuerdo? Si confirma el juego terminará en empate. Ingrese: Si/No para confirmar");
                String confirmacionEmpate = in.nextLine();
                
                while(!this.confirmacionValidarInput(confirmacionEmpate)){
                    System.out.println("Confirmacion incorrecta: Debe indicar SI/NO");
                    confirmacionEmpate = in.nextLine();
                }
                if(this.confirmacionResultado(confirmacionEmpate)){
                    System.out.println("La partida termina, el resultado es: Empate");
                    this.setPartidaActiva();
                }else{
                    System.out.println("La partida continuará");          
                }               
        
                break;

            default:
                //Validar jugada           
                if(this.jugadaValida(accion.toUpperCase())){
                    //System.out.println("Ingrese jugada de "+ jugadorUno.getNombre());
                    //String jugada = in.nextLine();
                    if (j==jugadorUno) {
                        if(t.celdaYaOcupada(accion)){
                            if(t.jugadorCeldaValido(accion, j)){
                               t.limpiarFicha(accion);
                               t.agregarFichaBlanca(accion); // ficha blanca
                               t.agregarEnMatrizJugadas(accion, j);
                               t.mostrarTablero(t.getBordes());
                               j=jugadorDos;                               
                            }else{
                                System.out.println("Jugada Invalida: El otro jugador ya jugo en esta celda");
                            }   
                        }else{
                            t.agregarFichaBlanca(accion); // ficha blanca
                            t.agregarEnMatrizJugadas(accion, j);
                            t.mostrarTablero(t.getBordes());
                            j=jugadorDos;                           
                        }
                    }else{
                       if(t.celdaYaOcupada(accion)){
                            if(t.jugadorCeldaValido(accion, j)){
                               t.limpiarFicha(accion);
                               t.agregarFichaNegra(accion); // ficha blanca
                               t.agregarEnMatrizJugadas(accion, j);
                               t.mostrarTablero(t.getBordes());
                               j=jugadorUno;                              
                            }else{
                                System.out.println("Jugada Invalida: El otro jugador ya jugo en esta celda");
                            }   
                        }else{
                            t.agregarFichaNegra(accion); // ficha blanca
                            t.agregarEnMatrizJugadas(accion, j);
                            t.mostrarTablero(t.getBordes());
                            j=jugadorUno;                           
                        }                        
                        
                  
                        
                        //System.out.println("Ingrese jugada de "+ jugadorDos.getNombre());
                        //jugada = in.nextLine();
                        //t.agregarFichaNegra(jugada); // ficha negra 
                        //t.mostrarTablero();
                    }
                
                }else{
                System.out.println("Ingrese una jugada valida:");

                }
            } 

            //accion = in.nextLine();
       
        if(!this.getPartidaActiva()){
            //La logica del juego terminado iria aca- ganadores etc.
            System.out.println("Juego terminado, el ganador es x");
        }  
            
            
            
        }
        
                

         

        
    }
            
    public boolean confirmacionValidarInput(String confirmacion){
        String confirmacionUp = confirmacion.toUpperCase();
        boolean validacionOk = false;
        if(confirmacionUp.equals("SI") || confirmacionUp.equals("NO")){
            validacionOk = true;
        }
        return validacionOk;
    }
    
    public boolean confirmacionResultado(String confirmacion){
        String confirmacionUp = confirmacion.toUpperCase();
        boolean usuarioConfirma = false;
        if(confirmacionUp.equals("SI")){
            usuarioConfirma = true;
        }else{
            if(confirmacionUp.equals("NO")){
                usuarioConfirma = false;
            }
        }
        return usuarioConfirma;
    
    }
}
