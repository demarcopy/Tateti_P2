
package dominio;

import static dominio.Tablero.getTableroJugadas;
import java.util.ArrayList;
import java.util.Scanner;
import programa.Interfaz;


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
        jugadorGanador.setVictoria();
        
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
    
    public void empiezaJuego(Jugador jugadorUno, Jugador jugadorDos, Tablero t, boolean partidaNueva){      
       // Tablero tab = new Tablero();
        t.generarTablero();  
        t.limpiarMatrizJugadas();
        this.setPartidaActiva(); 
        
        if(partidaNueva){
     
            System.out.println("Comenzando partida....");       
        
        }else{
            t.cargarTablero(jugadorUno, jugadorDos);
        
        }
        Jugador j=jugadorUno;

        
        while(this.getPartidaActiva()){
            
            System.out.println("\nJugador "+ j.getNombre() + " ingrese su comando:");
            System.out.println("Para colocar una ficha ingrese Fila(A,B,C), Columna(del 1 al 6) y orientacion (C,D o I para inverir)");
            System.out.println("Para rendirse ingrese X \nPara pedir ayuda ingrese H \nPara mostrar los titulos de los bordes ingrese B \nPara ocultar los titulos de los bordes ingrese N \nPara proponer un empate ingrese T");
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
                        jugadorUno.pierdeInvicto();
                    }else{
                        this.setJugadorGanador(jugadorUno);
                        jugadorDos.pierdeInvicto();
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
                if(j== jugadorUno){
                    jugadaGanadoraAyuda(j, "blanco");
                }else{
                    jugadaGanadoraAyuda(j,"negro");
                }
                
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
                               hayGanador(j);      
                               j=jugadorDos;                               
                            }else{
                                System.out.println("Jugada Invalida: El otro jugador ya jugo en esta celda");
                            }   
                        }else{
                            t.agregarFichaBlanca(accion); // ficha blanca
                            t.agregarEnMatrizJugadas(accion, j);
                            t.mostrarTablero(t.getBordes());
                            hayGanador(j);
                            j=jugadorDos;                           
                        }
                    }else{
                       if(t.celdaYaOcupada(accion)){
                            if(t.jugadorCeldaValido(accion, j)){
                               t.limpiarFicha(accion);
                               t.agregarFichaNegra(accion); // ficha blanca
                               t.agregarEnMatrizJugadas(accion, j);
                               t.mostrarTablero(t.getBordes());
                               hayGanador(j);
                               j=jugadorUno;                              
                            }else{
                                System.out.println("Jugada Invalida: El otro jugador ya jugo en esta celda");
                            }   
                        }else{
                            t.agregarFichaNegra(accion); // ficha blanca
                            t.agregarEnMatrizJugadas(accion, j);
                            t.mostrarTablero(t.getBordes());
                            hayGanador(j);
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
            System.out.println("Juego terminado, el ganador es: " + this.ganador.getNombre());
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

    public boolean hayGanador(Jugador jugadorEnTurno){
        boolean ganadorConfirmado = false;   
        
        Jugador jugador1 = this.getJugadoresPartida().get(0);
        Jugador jugador2 = this.getJugadoresPartida().get(1);
        
        // validar horizontal
        String letraGanadoraHorizontal = this.validacionGanadorHorizonal();
           
        //Validar vertical
        String letraGanadoraVertical = this.validacionGanadorVertical(); 
        
        //Validar diagonal
        String letraGanadoraDiagonalDesc = this.validacionGanadorDiagonalDesc(); 
        String letraGanadoraDiagonalAsc = this.validacionGanadorDiagonalAsc(); 
        
        boolean jugadorBlancoJugadaVictoria = fichaGanadoraBlanco(letraGanadoraHorizontal, letraGanadoraVertical, letraGanadoraDiagonalDesc, letraGanadoraDiagonalAsc);
        boolean jugadorNegroJugadaVictoria = fichaGanadoraNegro(letraGanadoraHorizontal, letraGanadoraVertical, letraGanadoraDiagonalDesc, letraGanadoraDiagonalAsc);
        
        if(jugadorBlancoJugadaVictoria && jugadorNegroJugadaVictoria){
            ganadorConfirmado = true;
            this.setPartidaActiva();
            this.setJugadorGanador(jugadorEnTurno);
            if(jugadorEnTurno == jugador1){
                jugador2.pierdeInvicto();  
            }else jugador1.pierdeInvicto();
        }else{
            if(jugadorBlancoJugadaVictoria){
                ganadorConfirmado = true;
                this.setPartidaActiva();
                this.setJugadorGanador(jugador1);
                jugador2.pierdeInvicto();            
            }
            if(jugadorNegroJugadaVictoria){
                ganadorConfirmado = true;
                this.setPartidaActiva();
                this.setJugadorGanador(jugador2);
                jugador1.pierdeInvicto();            
            }
        
        
        }
        
        
        /*
        if(fichaGanadoraBlanco(letraGanadoraHorizontal, letraGanadoraVertical, letraGanadoraDiagonalDesc, letraGanadoraDiagonalAsc)){
            //System.out.println("Hay ganador!! Jugador blanco -  " + jugador1.getNombre());
            ganadorConfirmado = true;
            this.setPartidaActiva();
            this.setJugadorGanador(jugador1);
            jugador2.pierdeInvicto();
        
        }
        
        if(fichaGanadoraNegro(letraGanadoraHorizontal, letraGanadoraVertical, letraGanadoraDiagonalDesc, letraGanadoraDiagonalAsc)){
            //System.out.println("Hay ganador!! Jugador negro -  " + jugador2.getNombre());      
            ganadorConfirmado = true;
            this.setPartidaActiva();
            this.setJugadorGanador(jugador2);
            jugador1.pierdeInvicto();
        }
        */           
        return ganadorConfirmado;
    }
    
    public boolean fichaGanadoraBlanco(String horizontal, String vertical, String diagonalDesc, String diagonalAsc){
        return horizontal.equals("O") ||  vertical.equals("O") ||  diagonalDesc.equals("O") ||  diagonalAsc.equals("O");
    }
    public boolean fichaGanadoraNegro(String horizontal, String vertical, String diagonalDesc, String diagonalAsc){
        return horizontal.equals("X") ||  vertical.equals("X") ||  diagonalDesc.equals("X") ||  diagonalAsc.equals("X");
    }
     // ===================== Métodos para validar el ganador =====================    
    public String validacionGanadorHorizonal(){
        String[][] tableroJugadas = Tablero.getTableroJugadas();
        String piezaGanadora = "";
        
        
        for(int i = 0; i <  tableroJugadas.length; i++){
            int contadorCero = 0;
            int contadorX = 0;
            for(int j = 0; j < 6; j = j + 2){            
                if (tableroJugadas[i][j] != null && tableroJugadas[i][j+1] != null){
                    char pieza1 = (char)tableroJugadas[i][j].charAt(2);
                    char pieza2 = (char)tableroJugadas[i][j+1].charAt(2);
                    
                    if(Character.toUpperCase(pieza1) == 'C' && Character.toUpperCase(pieza2) == 'D'){
                        contadorCero ++;
                    }
                   if(Character.toUpperCase(pieza1) == 'D' && Character.toUpperCase(pieza2) == 'C'){
                    contadorX ++;               
                   }                                  
                }            
            }
        if(contadorCero == 3){
            piezaGanadora = "O";
        }
        if(contadorX == 3){
            piezaGanadora = "X";
        }
        
        }
            
       return piezaGanadora;     
    }

    public String validacionGanadorVertical(){
        String[][] tableroJugadas = Tablero.getTableroJugadas();
        String piezaGanadora = "";
        for(int j = 0; j <  6; j = j+2){
            int contadorCero = 0;
            int contadorX = 0;
            
            for(int i = 0; i < 3; i++){            
                if (tableroJugadas[i][j] != null && tableroJugadas[i][j+1] != null){
                    char pieza1 = (char)tableroJugadas[i][j].charAt(2);
                    char pieza2 = (char)tableroJugadas[i][j+1].charAt(2);
                    if(Character.toUpperCase(pieza1) == 'C' && Character.toUpperCase(pieza2) == 'D'){
                        contadorCero ++;
                    }
                    if(Character.toUpperCase(pieza1) == 'D' && Character.toUpperCase(pieza2) == 'C'){
                     contadorX ++;               
                    }                                  
                }            
            }
        if(contadorCero == 3){
            piezaGanadora = "O";
        }
        if(contadorX == 3){
            piezaGanadora = "X";
        }
        
        }
            
       return piezaGanadora;     
    }
         
    public String validacionGanadorDiagonalDesc() {     
        String[][] tableroJugadas = Tablero.getTableroJugadas();
        String piezaGanadora = "";

        // Recorre columnas iniciales posibles
        for (int j = 0; j <= 3; j++) {
            int contadorCero = 0;
            int contadorX = 0; 
            int iteradorJ = 0;

            // Recorre las tres filas de la diagonal descendente
            for (int i = 0; i < 3; i++) {
                int colIzq = j + iteradorJ;
                int colDer = colIzq + 1;

                // Validación de límites y nulos
                if (tableroJugadas[i][colIzq] != null && tableroJugadas[i][colDer] != null) {
                    char pieza1 = tableroJugadas[i][colIzq].charAt(2);
                    char pieza2 = tableroJugadas[i][colDer].charAt(2);

                    if (Character.toUpperCase(pieza1) == 'C' && Character.toUpperCase(pieza2) == 'D') {
                        contadorCero++;
                    } else if (Character.toUpperCase(pieza1) == 'D' && Character.toUpperCase(pieza2) == 'C') {
                        contadorX++;
                    } else {
                        // Si la ficha no forma CD o DC, se corta la secuencia
                        contadorCero = contadorX = 0;
                        break;
                    }
                } else {
                    contadorCero = contadorX = 0;
                    break;
                }

                iteradorJ++;
            }

            if (contadorCero == 3) {
                piezaGanadora = "O";
                break;
            }
            if (contadorX == 3) {
                piezaGanadora = "X";
                break;
            }
        }

        return piezaGanadora;    
    }

    public String validacionGanadorDiagonalAsc() {     
        String[][] tableroJugadas = Tablero.getTableroJugadas();
        String piezaGanadora = "";

        // Recorre columnas iniciales posibles
        for (int j = 0; j <= 3; j++) {
            int contadorCero = 0;
            int contadorX = 0; 
            int iteradorJ = 0;

            // Empieza desde la fila inferior (2) y sube
            for (int i = 2; i >= 0; i--) {
                int fila = i;
                int colIzq = j + iteradorJ;
                int colDer = colIzq + 1;

                // Validación de límites y nulos
                if (tableroJugadas[fila][colIzq] != null && tableroJugadas[fila][colDer] != null) {
                    char pieza1 = tableroJugadas[fila][colIzq].charAt(2);
                    char pieza2 = tableroJugadas[fila][colDer].charAt(2);

                    if (Character.toUpperCase(pieza1) == 'C' && Character.toUpperCase(pieza2) == 'D') {
                        contadorCero++;
                    } else if (Character.toUpperCase(pieza1) == 'D' && Character.toUpperCase(pieza2) == 'C') {
                        contadorX++;
                    } else {
                        contadorCero = contadorX = 0;
                        break;
                    }
                } else {
                    contadorCero = contadorX = 0;
                    break;
                }

                iteradorJ++;
            }

            if (contadorCero == 3) {
                piezaGanadora = "O";
                break;
            }
            if (contadorX == 3) {
                piezaGanadora = "X";
                break;
            }
        }

        return piezaGanadora;    
    }

    // ===================== Métodos para jugada de ayuda =====================    
    
    public void jugadaGanadoraAyuda(Jugador jugadorAyudado, String colorJugador){
        String[][] tableroJugadas = Tablero.getTableroJugadas();
    
        jugadaGanadoraAyudaHorizontal(jugadorAyudado,colorJugador);
  
    }
    

// ===================== ESTO TODAVIA NO ESTA FUNCIONAL (WIP) =====================  
    public void jugadaGanadoraAyudaHorizontal(Jugador jugadorAyudado, String colorJugador){
        String[][] tableroJugadas = Tablero.getTableroJugadas();
        String nombreJugadorAyudado = jugadorAyudado.getNombre();
 
        
        for(int i = 0; i < tableroJugadas.length; i++){
            boolean otroJugadorOcupa = false;
            int contadorCero = 0;
            int contadorX = 0;
            String jugadaGanadora = "";   
                    
            for(int j = 0; j < tableroJugadas[0].length && !otroJugadorOcupa; j = j+2){
                char pieza1 = tableroJugadas[i][j].charAt(2);
                char pieza2 = tableroJugadas[i][j].charAt(2);
                String jugador = tableroJugadas[i][j].substring(3);
                
                System.out.println(jugador);
                if(jugador.equals(nombreJugadorAyudado)){
                    if(colorJugador.equals("blanco")){
                        if (pieza1 == 'C' && pieza2 == 'D') {
                         contadorCero++;
                        }else{
                           jugadaGanadora = jugadaGanadora + "A"+j+"C" + "  ";
                           jugadaGanadora = jugadaGanadora + "A"+j+"D" + "  ";
                        }                   
                    }else{
                        if (pieza1 == 'D' && pieza2 == 'C'){
                            contadorX++;
                        }   
                         else{
                           jugadaGanadora = jugadaGanadora + "A"+j+"D" + "  ";
                           jugadaGanadora = jugadaGanadora + "A"+j+"C" + "  ";
                        }                         
                    
                    }          
                }else{
                    otroJugadorOcupa = true;
                }
  
            }
        System.out.println(jugadaGanadora);
        }
    

    }
    
}
