// Trabajo desarrollado por: [Rodrigo Demarco(354653), Mauro López(364110)]
package dominio;


import java.util.ArrayList;
import java.util.Scanner;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;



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
        if((unaJugada.length() == 3) &&(primero=='A'|| primero=='B'|| primero=='C')&&((segundo >= '1') && (segundo <= '6'))&&(tercero=='C'|| tercero=='D' || tercero=='I')){
            valido = true;
        }
        return valido;
    }
    
    public void empiezaJuego(Jugador jugadorUno, Jugador jugadorDos, Tablero t, boolean partidaNueva){      
        t.generarTablero();  
        t.limpiarMatrizJugadas();
        this.setPartidaActiva();        
        if(partidaNueva){   
            System.out.println("Comenzando partida....");              
        }else{
            boolean comprobarCodigo=true;
            do {                
                System.out.println("Ingrese el codigo de la jugada completa: Separada por espacios");
                String codigoEntrada = in.nextLine();
                String [] codigos = codigoEntrada.split(" ");
            
                for (int i = 0; i < codigos.length; i++) {
                    String texto= codigos[i];
                    if (texto.length()!=3) {
                        comprobarCodigo= false;
                    } else 
                    if (!(this.jugadaValida(codigos[i].toUpperCase()))) {
                    System.out.println("Se detecto una jugada invalida, reingrese nuevamente");
                    comprobarCodigo= false;    
                    } 
                }
                if (comprobarCodigo) {
                t.cargarTablero(jugadorUno, jugadorDos, codigoEntrada); 
                }
            } while (!comprobarCodigo);
            
    
                   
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
                
                break;
            case "H":
                System.out.println("Brinda ayuda");  
                if(j== jugadorUno){
                    jugadaGanadoraAyuda(j, "blanco");
                }else{
                    jugadaGanadoraAyuda(j,"negro");
                }            
                break;
            case "B":
                System.out.println("Bordes en los titulos");
                t.setBordes(true);
                t.mostrarTablero(t.getBordes());             
                break;
            case "N":
                System.out.println("Sin bordes en los titulos");   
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
                        if(t.celdaYaOcupada(accion.toUpperCase())){
                            if(t.jugadorCeldaValido(accion.toUpperCase(), j)){ //Valida si jugo el otro jugador aca
                               if(jugadaDeInvertir(accion.toUpperCase())){
                                 t.invertirCelda(accion.toUpperCase(),j,"Blanco");                             
                                 t.mostrarTablero(t.getBordes());
                                 hayGanador(j);  
                                 hayEmpate(t);
                                 j=jugadorDos;
                               }                             
                               else{
                                   System.out.println("Ya hay ficha en esta celda, solo puede invertirla");
                               }                
                            }else{
                                System.out.println("Jugada Invalida: El otro jugador ya jugo en esta celda");
                            }   
                        }else{
                            t.agregarFichaBlanca(accion); // ficha blanca
                            t.agregarEnMatrizJugadas(accion, j);
                            t.mostrarTablero(t.getBordes());
                            hayGanador(j);
                            hayEmpate(t);
                            j=jugadorDos;                           
                        }
                    }else{
                       if(t.celdaYaOcupada(accion)){
                            if(t.jugadorCeldaValido(accion.toUpperCase(), j)){
                                if(jugadaDeInvertir(accion.toUpperCase())){
                                    t.invertirCelda(accion.toUpperCase(),j,"Negro");
                                    t.mostrarTablero(t.getBordes());
                                    hayGanador(j); 
                                    hayEmpate(t);
                                    j=jugadorUno;                                
                                }
                               else{
                                   System.out.println("Ya hay ficha en esta celda, solo puede invertirla");
                               }                                                                                          
                            }else{
                                System.out.println("Jugada Invalida: El otro jugador ya jugo en esta celda");
                            }   
                        }else{
                            t.agregarFichaNegra(accion); // ficha blanca
                            t.agregarEnMatrizJugadas(accion, j);
                            t.mostrarTablero(t.getBordes());
                            hayGanador(j);
                            hayEmpate(t);
                            j=jugadorUno;                           
                        }                        
                    }              
                }else{
                System.out.println("Ingrese una jugada valida:");
                }
            }     
        if(!this.getPartidaActiva()){
            //La logica del juego terminado iria aca- ganadores etc.
            if(!hayEmpate(t)){
                System.out.println("Juego terminado, el ganador es: " + this.ganador.getNombre());
                break;
            }else{
                System.out.println("Juego terminado, la partida finaliza en empate. ");
                break;
            }
            
        }            
        }     
    }
    
    public boolean jugadaDeInvertir(String codigo){
       char jugada = Character.toUpperCase(codigo.charAt(2)); 
       return jugada == 'I';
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
        return ganadorConfirmado;
    }
    
    public boolean hayEmpate(Tablero unTablero){
        boolean hayEmpate = false;
        if(unTablero.tableroEstaLleno()){
            this.setPartidaActiva();   
            hayEmpate = true;
        }
        return hayEmpate;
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
            List<String> celdasGanadorasO = new ArrayList<>();
            List<String> celdasGanadorasX = new ArrayList<>();
            for(int j = 0; j < 6; j = j + 2){            
                if (tableroJugadas[i][j] != null && tableroJugadas[i][j+1] != null){
                    char pieza1 = (char)tableroJugadas[i][j].charAt(2);
                    char pieza2 = (char)tableroJugadas[i][j+1].charAt(2);
                    
                    if(Character.toUpperCase(pieza1) == 'C' && Character.toUpperCase(pieza2) == 'D'){
                        contadorCero ++;
                        celdasGanadorasO.add("" + (char) ('A' + i) + (j + 1));
                        celdasGanadorasO.add("" + (char) ('A' + i) + (j + 2));
                    }
                    if(Character.toUpperCase(pieza1) == 'D' && Character.toUpperCase(pieza2) == 'C'){
                        contadorX ++;      
                        celdasGanadorasX.add("" + (char) ('A' + i) + (j + 1));
                        celdasGanadorasX.add("" + (char) ('A' + i) + (j + 2));
                    }                                  
                }            
            }
            if(contadorCero == 3){
                piezaGanadora = "O";
                Tablero t= new Tablero();
                t.generarTablero();
                t.setBordes(partidaActiva);
                for (String codigo : celdasGanadorasO) {
                    t.dibujarFichaGanadora(codigo, "O");   
                }
                t.mostrarTablero(true);
                break;
                
            }
            if(contadorX == 3){
                piezaGanadora = "X";
                Tablero t= new Tablero();
                t.generarTablero();
                t.setBordes(partidaActiva);
                for (String codigo : celdasGanadorasX) {
                    t.dibujarFichaGanadora(codigo, "X");
                }
                t.mostrarTablero(true);
                break;
            }       
        }            
        return piezaGanadora;     
    }

    public String validacionGanadorVertical() {
    String[][] tableroJugadas = Tablero.getTableroJugadas();
            
    String piezaGanadora = "";

    for (int j = 0; j < 5; j++) {
        int contadorO = 0;
        int contadorX = 0;
        List<String> celdasGanadorasO = new ArrayList<>();
        List<String> celdasGanadorasX = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            if (tableroJugadas[i][j] != null && tableroJugadas[i][j + 1] != null) {
                char pieza1 = tableroJugadas[i][j].charAt(2);
                char pieza2 = tableroJugadas[i][j + 1].charAt(2);

                if (Character.toUpperCase(pieza1) == 'C' && Character.toUpperCase(pieza2) == 'D') {
                    contadorO++;
                    celdasGanadorasO.add("" + (char) ('A' + i) + (j + 1));
                    celdasGanadorasO.add("" + (char) ('A' + i) + (j + 2));
                } else if (Character.toUpperCase(pieza1) == 'D' && Character.toUpperCase(pieza2) == 'C') {
                    contadorX++;
                    celdasGanadorasX.add("" + (char) ('A' + i) + (j + 1));
                    celdasGanadorasX.add("" + (char) ('A' + i) + (j + 2));
                }
            }
        }

        if (contadorO == 3) {
            piezaGanadora = "O";
            Tablero t= new Tablero();
            t.generarTablero();
            t.setBordes(partidaActiva);
            for (String codigo : celdasGanadorasO) {
                t.dibujarFichaGanadora(codigo, "O");   
            }
            t.mostrarTablero(true);
            break;
        }

        if (contadorX == 3) {
            piezaGanadora = "X";
            Tablero t= new Tablero();
            t.generarTablero();
            t.setBordes(partidaActiva);
            for (String codigo : celdasGanadorasX) {
                t.dibujarFichaGanadora(codigo, "X");
            }
            t.mostrarTablero(true);
            break;
        }
    }

    return piezaGanadora;
}

         
    public String validacionGanadorDiagonalDesc() {     
        String[][] tableroJugadas = Tablero.getTableroJugadas();
        String piezaGanadora = "";

        // Recorre columnas iniciales posibles
        for (int j = 0; j <= 3; j++) {
            int contadorO = 0;
            int contadorX = 0; 
            int iteradorJ = 0;
            List<String> celdasGanadorasO = new ArrayList<>();
            List<String> celdasGanadorasX = new ArrayList<>();

            // Recorre las tres filas de la diagonal descendente
            for (int i = 0; i < 3; i++) {
                int colIzq = j + iteradorJ;
                int colDer = colIzq + 1;

                // Validación de límites y nulos
                if (tableroJugadas[i][colIzq] != null && tableroJugadas[i][colDer] != null) {
                    char pieza1 = tableroJugadas[i][colIzq].charAt(2);
                    char pieza2 = tableroJugadas[i][colDer].charAt(2);

                    if (Character.toUpperCase(pieza1) == 'C' && Character.toUpperCase(pieza2) == 'D') {
                        contadorO++;
                        // Guarda las coordenadas reales (colIzq y colDer)
                        celdasGanadorasO.add("" + (char) ('A' + i) + (colIzq + 1));
                        celdasGanadorasO.add("" + (char) ('A' + i) + (colDer + 1));

                    } else if (Character.toUpperCase(pieza1) == 'D' && Character.toUpperCase(pieza2) == 'C') {
                        contadorX++;
                        celdasGanadorasX.add("" + (char) ('A' + i) + (colIzq + 1));
                        celdasGanadorasX.add("" + (char) ('A' + i) + (colDer + 1));
                    } else {
                        contadorO = contadorX = 0;
                        celdasGanadorasO.clear();
                        celdasGanadorasX.clear();
                        break;
                    }
                } else {
                    contadorO = contadorX = 0;
                    celdasGanadorasO.clear();
                    celdasGanadorasX.clear();
                    break;
                }
                iteradorJ++;
            }

            
            if (contadorO == 3) {
                piezaGanadora = "O";
                Tablero t = new Tablero();
                t.generarTablero();
                t.setBordes(partidaActiva);
                for (String codigo : celdasGanadorasO) {
                    t.dibujarFichaGanadora(codigo, "O");   
                }
                t.mostrarTablero(true);
                break;
            }

            
            if (contadorX == 3) {
                piezaGanadora = "X";
                Tablero t = new Tablero();
                t.generarTablero();
                t.setBordes(partidaActiva);
                for (String codigo : celdasGanadorasX) {
                    t.dibujarFichaGanadora(codigo, "X");
                }
                t.mostrarTablero(true);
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
            int contadorO = 0;
            int contadorX = 0; 
            int iteradorJ = 0;
            List<String> celdasGanadorasO = new ArrayList<>();
            List<String> celdasGanadorasX = new ArrayList<>();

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
                        contadorO++;
                        // Guarda las coordenadas reales
                        celdasGanadorasO.add("" + (char) ('A' + fila) + (colIzq + 1));
                        celdasGanadorasO.add("" + (char) ('A' + fila) + (colDer + 1));
                    } 
                    else if (Character.toUpperCase(pieza1) == 'D' && Character.toUpperCase(pieza2) == 'C') {
                        contadorX++;
                        celdasGanadorasX.add("" + (char) ('A' + fila) + (colIzq + 1));
                        celdasGanadorasX.add("" + (char) ('A' + fila) + (colDer + 1));
                    } 
                    else {
                        contadorO = contadorX = 0;
                        celdasGanadorasO.clear();
                        celdasGanadorasX.clear();
                        break;
                    }
                } else {
                    contadorO = contadorX = 0;
                    celdasGanadorasO.clear();
                    celdasGanadorasX.clear();
                    break;
                }
                iteradorJ++;
            }


            if (contadorO == 3) {
                piezaGanadora = "O";
                Tablero t = new Tablero();
                t.generarTablero();
                t.setBordes(partidaActiva);
                for (String codigo : celdasGanadorasO) {
                    t.dibujarFichaGanadora(codigo, "O");   
                }
                t.mostrarTablero(true);
                break;
            }


            if (contadorX == 3) {
                piezaGanadora = "X";
                Tablero t = new Tablero();
                t.generarTablero();
                t.setBordes(partidaActiva);
                for (String codigo : celdasGanadorasX) {
                    t.dibujarFichaGanadora(codigo, "X");
                }
                t.mostrarTablero(true);
                break;
            }
        }
        return piezaGanadora;    
}


    // ===================== Métodos para jugada de ayuda =====================    
    
    // Función principal que intenta encontrar jugada ganadora
    public void jugadaGanadoraAyuda(Jugador jugadorAyudado, String colorJugador) {
        // Intentamos encontrar jugada ganadora horizontal
        boolean encontradaHorizontal = jugadaGanadoraAyudaHorizontal(jugadorAyudado, colorJugador);
        if (encontradaHorizontal) return;

        // Intentamos encontrar jugada ganadora vertical
        boolean encontradaVertical = jugadaGanadoraAyudaVertical(jugadorAyudado, colorJugador);
        if (encontradaVertical) return;
        
        // Intentamos encontrar jugada ganadora diagonal desc
        boolean encontradaDiagonal = jugadaGanadoraAyudaDiagonal(jugadorAyudado, colorJugador);
        if (encontradaDiagonal) return;
        
        boolean encontradaInvertirHorizontal = jugadaGanadoraAyudaHorizontalInvertir(jugadorAyudado, colorJugador);
        if (encontradaInvertirHorizontal) return;
        
        boolean encontradaInvertirVertical = jugadaGanadoraAyudaVerticalInvertir(jugadorAyudado, colorJugador);
        if (encontradaInvertirVertical) return;
        
        boolean encontradaInvertirDiagonal = jugadaGanadoraAyudaDiagonalInvertir(jugadorAyudado, colorJugador);
        if (encontradaInvertirDiagonal) return;
              
        System.out.println("No se encontró jugada ganadora inmediata para " + jugadorAyudado.getNombre());
    }

    // Verifica jugada ganadora horizontal
    public boolean jugadaGanadoraAyudaHorizontal(Jugador jugadorAyudado, String colorJugador) {
        String[][] tableroOriginal = Tablero.getTableroJugadas();
        String[][] tableroCopia = copiarTablero(tableroOriginal);

        char fichaPrimera, fichaSegunda;
        if (colorJugador.equalsIgnoreCase("blanco")) {
            fichaPrimera = 'C';
            fichaSegunda = 'D';
        } else {
            fichaPrimera = 'D';
            fichaSegunda = 'C';
        }

        for (int i = 0; i < tableroCopia.length; i++) {
            for (int j = 0; j <= 4; j += 2) {
                for (int k = 0; k < 2; k++) {
                    int col = j + k;
                    if (tableroCopia[i][col] == null) {
                        char fichaAColocar;
                        if (k == 0) fichaAColocar = fichaPrimera;
                        else fichaAColocar = fichaSegunda;
                        tableroCopia[i][col] = "X" + (col + 1) + fichaAColocar;
                        if (filaCompleta(tableroCopia, i, fichaPrimera, fichaSegunda)) {
                            char fila = (char) ('A' + i);
                            System.out.println("Jugada recomendada para ganar horizontal: " + fila + (col + 1) + fichaAColocar);
                            return true;
                        }
                        tableroCopia[i][col] = null;
                    }
                }
            }
        }
        return false;
    }

        // Verifica jugada ganadora vertical
    public boolean jugadaGanadoraAyudaVertical(Jugador jugadorAyudado, String colorJugador) {
            String[][] tableroOriginal = Tablero.getTableroJugadas();
            String[][] tableroCopia = copiarTablero(tableroOriginal);
            boolean hayJugadaGanadora= false;
            char fichaPrimera, fichaSegunda;
            if (colorJugador.equalsIgnoreCase("blanco")) {
                fichaPrimera = 'C';
                fichaSegunda = 'D';
            } else {
                fichaPrimera = 'D';
                fichaSegunda = 'C';
            }

            int filas = tableroCopia.length;
            int columnas = tableroCopia[0].length;

            for(int j = 0; j <  5; j++){
                    String filasDondeHAy="";
                    int contadorCero = 0;
                    int contadorX = 0;
                    for(int i = 0; i < 3; i++){     
                        if (tableroCopia[i][j] != null && tableroCopia[i][j+1] != null){
                            char pieza1 = (char)tableroCopia[i][j].charAt(2);
                            char pieza2 = (char)tableroCopia[i][j+1].charAt(2);
                            if(Character.toUpperCase(pieza1) == 'C' && Character.toUpperCase(pieza2) == 'D'){
                                contadorCero ++;
                                if (i==0) {
                                    filasDondeHAy+="A"; 
                                }
                                if (i==1) {
                                    filasDondeHAy+="B"; 
                                }
                                if (i==2) {
                                    filasDondeHAy+="C"; 
                                }
                            }
                            if(Character.toUpperCase(pieza1) == 'D' && Character.toUpperCase(pieza2) == 'C'){
                                contadorX ++;   
                                if (i==0) {
                                    filasDondeHAy+="A"; 
                                }
                                if (i==1) {
                                    filasDondeHAy+="B"; 
                                }
                                if (i==2) {
                                    filasDondeHAy+="C"; 
                                }
                            }                                  
                        }            
                    }
                    int filadondenoHay=0;
                    if(contadorCero == 2 && colorJugador.equalsIgnoreCase("blanco")){
                        char pieza1 =0;
                        char pieza2 =0;
                        if (filasDondeHAy.equals("AB")) {
                            filadondenoHay=2;
                            if (tableroCopia[filadondenoHay][j]!=null) {
                                pieza1 = (char)tableroCopia[filadondenoHay][j].charAt(2);
                            }

                            if (tableroCopia[filadondenoHay][j+1]!=null) {
                                pieza2 = (char)tableroCopia[filadondenoHay][j+1].charAt(2);
                            }

                            if (Character.toUpperCase(pieza1) == 'C' && tableroCopia[filadondenoHay][j+1]==null ) {
                                int col= j+2;
                                System.out.println("Jugada ganadora : C" + col +"D");
                                hayJugadaGanadora= true;
                            }
                            if (Character.toUpperCase(pieza2) == 'D' && tableroCopia[filadondenoHay][j]==null) {
                                int col= j+1;
                                System.out.println("Jugada ganadora : C" + col +"C");
                                hayJugadaGanadora= true;
                            }

                        }
                        if (filasDondeHAy.equals("BC")) {
                            filadondenoHay=0;
                            if (tableroCopia[filadondenoHay][j]!=null) {
                                pieza1 = (char)tableroCopia[filadondenoHay][j].charAt(2);
                            }

                            if (tableroCopia[filadondenoHay][j+1]!=null) {
                                pieza2 = (char)tableroCopia[filadondenoHay][j+1].charAt(2);
                            }

                            if (Character.toUpperCase(pieza1) == 'C' && tableroCopia[filadondenoHay][j+1]==null) {
                                int col= j+2;
                                System.out.println("Jugada ganadora : A" + col +"D");
                                hayJugadaGanadora= true;
                            }
                            if (Character.toUpperCase(pieza2) == 'D'&& tableroCopia[filadondenoHay][j]==null) {
                                int col= j+1;
                                System.out.println("Jugada ganadora : A" + col +"C");
                                hayJugadaGanadora= true;
                            } 
                        }
                        if (filasDondeHAy.equals("AC")) {
                            filadondenoHay=1;
                            if (tableroCopia[filadondenoHay][j]!=null) {
                                pieza1 = (char)tableroCopia[filadondenoHay][j].charAt(2);
                            }

                            if (tableroCopia[filadondenoHay][j+1]!=null) {
                                pieza2 = (char)tableroCopia[filadondenoHay][j+1].charAt(2);
                            }

                            if (Character.toUpperCase(pieza1) == 'C'&& tableroCopia[filadondenoHay][j+1]==null) {
                                int col= j+2;
                                System.out.println("Jugada ganadora : B" + col +"D");
                                hayJugadaGanadora= true;
                            }
                            if (Character.toUpperCase(pieza2) == 'D'&& tableroCopia[filadondenoHay][j]==null) {
                                int col= j+1;
                                System.out.println("Jugada ganadora : B" + col +"C");
                                hayJugadaGanadora= true;
                            }
                        }
                    }
                    if(contadorX == 2 && colorJugador.equalsIgnoreCase("negro")){
                        char pieza1 =0;
                        char pieza2 =0;
                        if (filasDondeHAy.equals("AB")) {
                            filadondenoHay=2;
                            if (tableroCopia[filadondenoHay][j]!=null) {
                                pieza1 = (char)tableroCopia[filadondenoHay][j].charAt(2);
                            }

                            if (tableroCopia[filadondenoHay][j+1]!=null) {
                                pieza2 = (char)tableroCopia[filadondenoHay][j+1].charAt(2);
                            }

                            if (Character.toUpperCase(pieza1) == 'D'&& tableroCopia[filadondenoHay][j+1]==null) {
                                int col= j+2;
                                System.out.println("Jugada ganadora : C" + col +"C");
                                hayJugadaGanadora= true;
                            }
                            if (Character.toUpperCase(pieza2) == 'C'&& tableroCopia[filadondenoHay][j]==null) {
                                int col= j+1;
                                System.out.println("Jugada ganadora : C" + col +"D");
                                hayJugadaGanadora= true;
                            }

                        }
                        if (filasDondeHAy.equals("BC")) {
                            filadondenoHay=0;
                            if (tableroCopia[filadondenoHay][j]!=null) {
                                pieza1 = (char)tableroCopia[filadondenoHay][j].charAt(2);
                            }

                            if (tableroCopia[filadondenoHay][j+1]!=null) {
                                pieza2 = (char)tableroCopia[filadondenoHay][j+1].charAt(2);
                            }

                            if (Character.toUpperCase(pieza1) == 'D'&& tableroCopia[filadondenoHay][j+1]==null) {
                                int col= j+2;
                                System.out.println("Jugada ganadora : A" + col +"C");
                                hayJugadaGanadora= true;
                            }
                            if (Character.toUpperCase(pieza2) == 'C'&& tableroCopia[filadondenoHay][j]==null) {
                                int col= j+1;
                                System.out.println("Jugada ganadora : A" + col +"D");
                                hayJugadaGanadora= true;
                            } 
                        }
                        if (filasDondeHAy.equals("AC")) {
                            filadondenoHay=1;
                            if (tableroCopia[filadondenoHay][j]!=null) {
                                pieza1 = (char)tableroCopia[filadondenoHay][j].charAt(2);
                            }

                            if (tableroCopia[filadondenoHay][j+1]!=null) {
                                pieza2 = (char)tableroCopia[filadondenoHay][j+1].charAt(2);
                            }

                            if (Character.toUpperCase(pieza1) == 'D'&& tableroCopia[filadondenoHay][j+1]==null) {
                                int col= j+2;
                                System.out.println("Jugada ganadora : B" + col +"C");
                                hayJugadaGanadora= true;
                            }
                            if (Character.toUpperCase(pieza2) == 'C'&& tableroCopia[filadondenoHay][j]==null) {
                                int col= j+1;
                                System.out.println("Jugada ganadora : B" + col +"D");
                                hayJugadaGanadora= true;
                            }
                        }    
                    }
                }
            return hayJugadaGanadora;
    }
    
    public boolean jugadaGanadoraAyudaDiagonal(Jugador jugadorAyudado, String colorJugador) {
        String[][] tablero = Tablero.getTableroJugadas();
        boolean hayJugadaGanadora = false;

        // Definir combinación de fichas según color
        char fichaIzq;
        char fichaDer;
        if (colorJugador.equalsIgnoreCase("blanco")) {
            fichaIzq = 'C';
            fichaDer = 'D';
        } else {
            fichaIzq = 'D';
            fichaDer = 'C';
        }

        int filas = tablero.length;
        int columnas = tablero[0].length;

        // ---------------- Diagonales descendentes (↘) ----------------
        for (int colInicio = 0; colInicio <= columnas - 4; colInicio++) {
            int[][] pares = new int[3][2];
            pares[0][0] = colInicio; pares[0][1] = colInicio + 1;
            pares[1][0] = colInicio + 1; pares[1][1] = colInicio + 2;
            pares[2][0] = colInicio + 2; pares[2][1] = colInicio + 3;

            int filasCompletas = 0;
            int filaIncompleta = -1;

            for (int fila = 0; fila < 3; fila++) {
                int cIzq = pares[fila][0];
                int cDer = pares[fila][1];

                if (tablero[fila][cIzq] == null || tablero[fila][cDer] == null) {
                    // si hay null, se puede recomendar
                    filaIncompleta = fila;
                    continue;
                }

                char ficha1 = Character.toUpperCase(tablero[fila][cIzq].charAt(2));
                char ficha2 = Character.toUpperCase(tablero[fila][cDer].charAt(2));

                if (ficha1 == fichaIzq && ficha2 == fichaDer) {
                    filasCompletas++;
                } else if (tablero[fila][cIzq].contains(colorJugador) || tablero[fila][cDer].contains(colorJugador)) {
                    filaIncompleta = fila; // fila con posibilidad de invertir
                } else {
                    // la diagonal se rompe por ficha de otro jugador
                    filasCompletas = 0;
                    filaIncompleta = -1;
                    break;
                }
            }

            if (filasCompletas == 2 && filaIncompleta != -1) {
                int cIzq = pares[filaIncompleta][0];
                int cDer = pares[filaIncompleta][1];
                char filaChar = (char) ('A' + filaIncompleta);

                boolean izqCorrecta = tablero[filaIncompleta][cIzq] != null &&
                        Character.toUpperCase(tablero[filaIncompleta][cIzq].charAt(2)) == fichaIzq;
                boolean derCorrecta = tablero[filaIncompleta][cDer] != null &&
                        Character.toUpperCase(tablero[filaIncompleta][cDer].charAt(2)) == fichaDer;
                        System.out.println(tablero[filaIncompleta][cIzq]);
                        System.out.println(tablero[filaIncompleta][cIzq]);
                // Caso 1: izquierda correcta, derecha no
                if (izqCorrecta && !derCorrecta) {
                    if (tablero[filaIncompleta][cDer] == null) {
                        System.out.println("Jugada ganadora diagonal descendente: " + filaChar + (cDer + 1) + fichaDer);
                        return true;
                    } else if (tablero[filaIncompleta][cDer].contains(jugadorAyudado.getNombre())) {
                        System.out.println("Jugada ganadora diagonal descendente: " + filaChar + (cDer + 1) + "I");
                        return true;
                    }
                }

                // Caso 2: derecha correcta, izquierda no
                if (!izqCorrecta && derCorrecta) {
                    if (tablero[filaIncompleta][cIzq] == null) {
                        System.out.println("Jugada ganadora diagonal descendente: " + filaChar + (cIzq + 1) + fichaIzq);
                        return true;
                    } else if (tablero[filaIncompleta][cIzq].contains(jugadorAyudado.getNombre())) {
                        System.out.println("Jugada ganadora diagonal descendente: " + filaChar + (cIzq + 1) + "I");
                        return true;
                    }
                }
            }
        }

        // ---------------- Diagonales ascendentes (↗) ----------------
        for (int colInicio = 0; colInicio <= columnas - 4; colInicio++) {
            int[][] pares = new int[3][2];
            pares[0][0] = colInicio; pares[0][1] = colInicio + 1;
            pares[1][0] = colInicio + 1; pares[1][1] = colInicio + 2;
            pares[2][0] = colInicio + 2; pares[2][1] = colInicio + 3;

            int filasCompletas = 0;
            int filaIncompleta = -1;

            for (int i = 2; i >= 0; i--) {
                int fila = i;
                int indexPar = 2 - i;
                int cIzq = pares[indexPar][0];
                int cDer = pares[indexPar][1];

                if (tablero[fila][cIzq] == null || tablero[fila][cDer] == null) {
                    filaIncompleta = fila;
                    continue;
                }
                char ficha1 = Character.toUpperCase(tablero[fila][cIzq].charAt(2));
                char ficha2 = Character.toUpperCase(tablero[fila][cDer].charAt(2));

                if (ficha1 == fichaIzq && ficha2 == fichaDer) {
                    filasCompletas++;
                } else if (tablero[fila][cIzq].contains(colorJugador) || tablero[fila][cDer].contains(colorJugador)) {
                    filaIncompleta = fila;
                } else {
                    filasCompletas = 0;
                    filaIncompleta = -1;
                    break;
                }
            }

            if (filasCompletas == 2 && filaIncompleta != -1) {
                int indexPar = 2 - filaIncompleta;
                int cIzq = pares[indexPar][0];
                int cDer = pares[indexPar][1];
                char filaChar = (char) ('A' + filaIncompleta);

                boolean izqCorrecta = tablero[filaIncompleta][cIzq] != null &&
                        Character.toUpperCase(tablero[filaIncompleta][cIzq].charAt(2)) == fichaIzq;
                boolean derCorrecta = tablero[filaIncompleta][cDer] != null &&
                        Character.toUpperCase(tablero[filaIncompleta][cDer].charAt(2)) == fichaDer;

                // Caso 1: izquierda correcta, derecha no
                if (izqCorrecta && !derCorrecta) {
                    if (tablero[filaIncompleta][cDer] == null) {
                        System.out.println("Jugada ganadora diagonal ascendente: " + filaChar + (cDer + 1) + fichaDer);
                        return true;
                    } else if (tablero[filaIncompleta][cDer].contains(jugadorAyudado.getNombre())) {
                        System.out.println("Jugada ganadora diagonal ascendente: " + filaChar + (cDer + 1) + "I");
                        return true;
                    }
                }

                // Caso 2: derecha correcta, izquierda no
                if (!izqCorrecta && derCorrecta) {
                    if (tablero[filaIncompleta][cIzq] == null) {
                        System.out.println("Jugada ganadora diagonal ascendente: " + filaChar + (cIzq + 1) + fichaIzq);
                        return true;
                    } else if (tablero[filaIncompleta][cIzq].contains(jugadorAyudado.getNombre())) {
                        System.out.println("Jugada ganadora diagonal ascendente: " + filaChar + (cIzq + 1) + "I");
                        return true;
                    }
                }
            }
        }

        return hayJugadaGanadora;
    }
  
    public boolean jugadaGanadoraAyudaDiagonalInvertir(Jugador jugadorAyudado, String colorJugador) {
    String[][] tablero = Tablero.getTableroJugadas();
    boolean hayJugadaGanadora = false;

    // Definir combinación de fichas según color
    char fichaIzq = colorJugador.equalsIgnoreCase("blanco") ? 'C' : 'D';
    char fichaDer = colorJugador.equalsIgnoreCase("blanco") ? 'D' : 'C';

    int filas = tablero.length;
    int columnas = tablero[0].length;

    // ---------------- Diagonales descendentes (↘) ----------------
    for (int colInicio = 0; colInicio <= columnas - 4; colInicio++) { // evita overflow
        int[][] pares = new int[3][2];
        pares[0][0] = colInicio; pares[0][1] = colInicio + 1;
        pares[1][0] = colInicio + 1; pares[1][1] = colInicio + 2;
        pares[2][0] = colInicio + 2; pares[2][1] = colInicio + 3;

        int filasCompletas = 0;
        int filaIncompleta = -1;

        for (int fila = 0; fila < 3; fila++) {
            int cIzq = pares[fila][0];
            int cDer = pares[fila][1];
            boolean izqCorrecta = tablero[fila][cIzq] != null &&
                    Character.toUpperCase(tablero[fila][cIzq].charAt(2)) == fichaIzq;
            boolean derCorrecta = tablero[fila][cDer] != null &&
                    Character.toUpperCase(tablero[fila][cDer].charAt(2)) == fichaDer;

            if (izqCorrecta && derCorrecta) filasCompletas++;
            else filaIncompleta = fila;
        }

        if (filasCompletas == 2 && filaIncompleta != -1) {
            int cIzq = pares[filaIncompleta][0];
            int cDer = pares[filaIncompleta][1];
            char filaChar = (char) ('A' + filaIncompleta);
            boolean izqCorrecta = tablero[filaIncompleta][cIzq] != null &&
                    Character.toUpperCase(tablero[filaIncompleta][cIzq].charAt(2)) == fichaIzq;
            boolean derCorrecta = tablero[filaIncompleta][cDer] != null &&
                    Character.toUpperCase(tablero[filaIncompleta][cDer].charAt(2)) == fichaDer;

            if (izqCorrecta && !derCorrecta) {
                System.out.println("Jugada ganadora diagonal descendente: " + filaChar + (cDer + 1) + "I");
                return true;
            }
            if (!izqCorrecta && derCorrecta) {
                System.out.println("Jugada ganadora diagonal descendente: " + filaChar + (cIzq + 1) + "I");
                return true;
            }
        }
    }

    // ---------------- Diagonales ascendentes (↗) ----------------
    for (int colInicio = 0; colInicio <= columnas - 4; colInicio++) { // evita overflow
        int[][] pares = new int[3][2];
        pares[0][0] = colInicio; pares[0][1] = colInicio + 1;
        pares[1][0] = colInicio + 1; pares[1][1] = colInicio + 2;
        pares[2][0] = colInicio + 2; pares[2][1] = colInicio + 3;

        int filasCompletas = 0;
        int filaIncompleta = -1;

        for (int i = 2; i >= 0; i--) { // recorre de abajo hacia arriba
            int fila = i;
            int indexPar = 2 - i; // mapea fila con par
            int cIzq = pares[indexPar][0];
            int cDer = pares[indexPar][1];

            boolean izqCorrecta = tablero[fila][cIzq] != null &&
                    Character.toUpperCase(tablero[fila][cIzq].charAt(2)) == fichaIzq;
            boolean derCorrecta = tablero[fila][cDer] != null &&
                    Character.toUpperCase(tablero[fila][cDer].charAt(2)) == fichaDer;

            if (izqCorrecta && derCorrecta) filasCompletas++;
            else filaIncompleta = fila;
        }

        if (filasCompletas == 2 && filaIncompleta != -1) {
            int indexPar = 2 - filaIncompleta;
            int cIzq = pares[indexPar][0];
            int cDer = pares[indexPar][1];
            char filaChar = (char) ('A' + filaIncompleta);
            boolean izqCorrecta = tablero[filaIncompleta][cIzq] != null &&
                    Character.toUpperCase(tablero[filaIncompleta][cIzq].charAt(2)) == fichaIzq;
            boolean derCorrecta = tablero[filaIncompleta][cDer] != null &&
                    Character.toUpperCase(tablero[filaIncompleta][cDer].charAt(2)) == fichaDer;

            if (izqCorrecta && !derCorrecta) {
                System.out.println("Jugada ganadora diagonal ascendente: " + filaChar + (cDer + 1) + "I");
                return true;
            }
            if (!izqCorrecta && derCorrecta) {
                System.out.println("Jugada ganadora diagonal ascendente: " + filaChar + (cIzq + 1) + "I");
                return true;
            }
        }
    }

    return hayJugadaGanadora;
}

   
    public boolean jugadaGanadoraAyudaHorizontalInvertir(Jugador jugadorAyudado, String colorJugador) {
        String[][] tableroOriginal = Tablero.getTableroJugadas();
        String[][] tableroCopia = copiarTablero(tableroOriginal);

        boolean hayJugadaGanadora = false;

        for (int i = 0; i < tableroCopia.length; i++) {
            int contadorO = 0;
            int contadorX = 0;
            boolean hayNull = false;
            String columnasCorrectas = "";

            for (int j = 0; j < tableroCopia[i].length - 1; j += 2) {
                String actual = tableroCopia[i][j];
                String siguiente = tableroCopia[i][j + 1];

                if (actual == null || siguiente == null) {
                    contadorO = 0;
                    contadorX = 0;
                    hayNull = true;
                    columnasCorrectas = "";
                    continue;
                }

                char ficha1 = actual.charAt(2);
                char ficha2 = siguiente.charAt(2);

                if (Character.toUpperCase(ficha1) == 'C' && Character.toUpperCase(ficha2) == 'D') {
                    contadorO++;
                    columnasCorrectas += j + "" + (j + 1);
                } else if (Character.toUpperCase(ficha1) == 'D' && Character.toUpperCase(ficha2) == 'C') {
                    contadorX++;
                    columnasCorrectas += j + "" + (j + 1);
                }
            }

            if (colorJugador.equalsIgnoreCase("blanco") && contadorO == 2 && !hayNull) {

                if (columnasCorrectas.contentEquals("0123")) {
                    int col1=4;
                    int col2=5;
                    char pieza1 = (char)tableroCopia[i][col1].charAt(2);
                    char pieza2 = (char)tableroCopia[i][col2].charAt(2);
                    String f="";
                    if(i==0) f="A";
                    if(i==1) f="B";
                    if(i==2) f="C";
                    if (Character.toUpperCase(pieza1) == 'C') {
                        System.out.println("Jugada ganadora : "+ f + (col2+1) +"I");
                        hayJugadaGanadora = true;
                    }
                    if (Character.toUpperCase(pieza2) == 'D') {
                        System.out.println("Jugada ganadora : "+ f + (col1+1) +"I");
                        hayJugadaGanadora = true;
                    }
                }
                if (columnasCorrectas.contentEquals("0145")) {
                    int col1=2;
                    int col2=3;
                    char pieza1 = (char)tableroCopia[i][col1].charAt(2);
                    char pieza2 = (char)tableroCopia[i][col2].charAt(2);
                    String f="";
                    if(i==0) f="A";
                    if(i==1) f="B";
                    if(i==2) f="C";
                    if (Character.toUpperCase(pieza1) == 'C') {
                        System.out.println("Jugada ganadora : "+ f + (col2+1) +"I");
                        hayJugadaGanadora = true;
                    }
                    if (Character.toUpperCase(pieza2) == 'D') {
                        System.out.println("Jugada ganadora : "+ f + (col1+1) +"I");
                        hayJugadaGanadora = true;
                    }
                }
                if (columnasCorrectas.contentEquals("2345")) {
                    int col1=0;
                    int col2=1;
                    char pieza1 = (char)tableroCopia[i][col1].charAt(2);
                    char pieza2 = (char)tableroCopia[i][col2].charAt(2);
                    String f="";
                    if(i==0) f="A";
                    if(i==1) f="B";
                    if(i==2) f="C";
                    if (Character.toUpperCase(pieza1) == 'C') {
                        System.out.println("Jugada ganadora : "+ f + (col2+1) +"I");
                        hayJugadaGanadora = true;
                    }
                    if (Character.toUpperCase(pieza2) == 'D') {
                        System.out.println("Jugada ganadora : "+ f + (col1+1) +"I");
                        hayJugadaGanadora = true;
                    }
                }

            }

            if (colorJugador.equalsIgnoreCase("negro") && contadorX == 2 && !hayNull) {
                if (columnasCorrectas.contentEquals("0123")) {
                    int col1=4;
                    int col2=5;
                    char pieza1 = (char)tableroCopia[i][col1].charAt(2);
                    char pieza2 = (char)tableroCopia[i][col2].charAt(2);
                    String f="";
                    if(i==0) f="A";
                    if(i==1) f="B";
                    if(i==2) f="C";
                    if (Character.toUpperCase(pieza1) == 'D') {
                        System.out.println("Jugada ganadora : "+ f + (col2+1) +"I");
                        hayJugadaGanadora = true;
                    }
                    if (Character.toUpperCase(pieza2) == 'C') {
                        System.out.println("Jugada ganadora : "+ f + (col1+1) +"I");
                        hayJugadaGanadora = true;
                    }
                }
                if (columnasCorrectas.contentEquals("0145")) {
                    int col1=2;
                    int col2=3;
                    char pieza1 = (char)tableroCopia[i][col1].charAt(2);
                    char pieza2 = (char)tableroCopia[i][col2].charAt(2);
                    String f="";
                    if(i==0) f="A";
                    if(i==1) f="B";
                    if(i==2) f="C";
                    if (Character.toUpperCase(pieza1) == 'D') {
                        System.out.println("Jugada ganadora : "+ f + (col2+1) +"I");
                        hayJugadaGanadora = true;
                    }
                    if (Character.toUpperCase(pieza2) == 'C') {
                        System.out.println("Jugada ganadora : "+ f + (col1+1) +"I");
                        hayJugadaGanadora = true;
                    }
                }
                if (columnasCorrectas.contentEquals("2345")) {
                    int col1=0;
                    int col2=1;
                    char pieza1 = (char)tableroCopia[i][col1].charAt(2);
                    char pieza2 = (char)tableroCopia[i][col2].charAt(2);
                    String f="";
                    if(i==0) f="A";
                    if(i==1) f="B";
                    if(i==2) f="C";
                    if (Character.toUpperCase(pieza1) == 'D') {
                        System.out.println("Jugada ganadora : "+ f + (col2+1) +"I");
                        hayJugadaGanadora = true;
                    }
                    if (Character.toUpperCase(pieza2) == 'C') {
                        System.out.println("Jugada ganadora : "+ f + (col1+1) +"I");
                        hayJugadaGanadora = true;
                    }
                }
            }
        }

        return hayJugadaGanadora;
    }

    public boolean jugadaGanadoraAyudaVerticalInvertir(Jugador jugadorAyudado, String colorJugador) {
        String[][] tableroOriginal = Tablero.getTableroJugadas();
        String[][] tableroCopia = copiarTablero(tableroOriginal);
        boolean hayJugadaGanadora = false;

        char fichaPrimera, fichaSegunda;
        if (colorJugador.equalsIgnoreCase("blanco")) {
            fichaPrimera = 'C';
            fichaSegunda = 'D';
        } else {
            fichaPrimera = 'D';
            fichaSegunda = 'C';
        }

        int filas = tableroCopia.length;
        int columnas = tableroCopia[0].length;

        for (int j = 0; j < columnas - 1; j++) { // recorremos columna por columna
            int contadorO = 0;
            int contadorX = 0;
            boolean hayNull = false;
            String filasCorrectas = "";
            String columnasCorrectas = ""; // solo guardaremos la primera pareja de columnas

            for (int i = 0; i < filas; i++) {
                String actual = tableroCopia[i][j];
                String siguiente = tableroCopia[i][j + 1];

                if (actual == null || siguiente == null) {
                    contadorO = 0;
                    contadorX = 0;
                    hayNull = true;
                    filasCorrectas = "";
                    columnasCorrectas = "";
                    continue;
                }

                char ficha1 = actual.charAt(2);
                char ficha2 = siguiente.charAt(2);

                if (Character.toUpperCase(ficha1) == 'C' && Character.toUpperCase(ficha2) == 'D') {
                    contadorO++;
                    filasCorrectas += (char)('A' + i);
                    if (columnasCorrectas.isEmpty()) columnasCorrectas = "" + j + (j + 1);
                } else if (Character.toUpperCase(ficha1) == 'D' && Character.toUpperCase(ficha2) == 'C') {
                    contadorX++;
                    filasCorrectas += (char)('A' + i);
                    if (columnasCorrectas.isEmpty()) columnasCorrectas = "" + j + (j + 1);
                }
            }

            // IF listo para completar la lógica de jugada ganadora
            if (colorJugador.equalsIgnoreCase("blanco") && contadorO == 2 && !hayNull) {
                char pieza1 =0;
                char pieza2 =0;
                int filaIncorrecta=0;
                if (filasCorrectas.equals("AB")) {
                    filaIncorrecta=2;
                    pieza1 = (char)tableroCopia[filaIncorrecta][j].charAt(2);
                    pieza2 = (char)tableroCopia[filaIncorrecta][j+1].charAt(2);
                    if (Character.toUpperCase(pieza1) == 'C') {
                            int col= j+2;
                            System.out.println("Jugada ganadora : C" + col +"I");
                            hayJugadaGanadora= true;
                        }
                    if (Character.toUpperCase(pieza2) == 'D') {
                            int col= j+1;
                            System.out.println("Jugada ganadora : C" + col +"I");
                            hayJugadaGanadora= true;
                     }    

                }
                if (filasCorrectas.equals("BC")) {
                    filaIncorrecta=0;
                    pieza1 = (char)tableroCopia[filaIncorrecta][j].charAt(2);
                    pieza2 = (char)tableroCopia[filaIncorrecta][j+1].charAt(2);
                    if (Character.toUpperCase(pieza1) == 'C') {
                            int col= j+2;
                            System.out.println("Jugada ganadora : A" + col +"I");
                            hayJugadaGanadora= true;
                        }
                    if (Character.toUpperCase(pieza2) == 'D') {
                            int col= j+1;
                            System.out.println("Jugada ganadora : A" + col +"I");
                            hayJugadaGanadora= true;
                     }    

                }
                if (filasCorrectas.equals("AC")) {
                    filaIncorrecta=1;
                    pieza1 = (char)tableroCopia[filaIncorrecta][j].charAt(2);
                    pieza2 = (char)tableroCopia[filaIncorrecta][j+1].charAt(2);
                    if (Character.toUpperCase(pieza1) == 'C') {
                            int col= j+2;
                            System.out.println("Jugada ganadora : B" + col +"I");
                            hayJugadaGanadora= true;
                        }
                    if (Character.toUpperCase(pieza2) == 'D') {
                            int col= j+1;
                            System.out.println("Jugada ganadora : B" + col +"I");
                            hayJugadaGanadora= true;
                     }    

                }
            }
            if (colorJugador.equalsIgnoreCase("negro") && contadorX == 2 && !hayNull) {
                char pieza1 =0;
                char pieza2 =0;
                int filaIncorrecta=0;
                if (filasCorrectas.equals("AB")) {
                    filaIncorrecta=2;
                    pieza1 = (char)tableroCopia[filaIncorrecta][j].charAt(2);
                    pieza2 = (char)tableroCopia[filaIncorrecta][j+1].charAt(2);
                    if (Character.toUpperCase(pieza1) == 'D') {
                            int col= j+2;
                            System.out.println("Jugada ganadora : C" + col +"I");
                            hayJugadaGanadora= true;
                        }
                    if (Character.toUpperCase(pieza2) == 'C') {
                            int col= j+1;
                            System.out.println("Jugada ganadora : C" + col +"I");
                            hayJugadaGanadora= true;
                     }    

                }
                if (filasCorrectas.equals("BC")) {
                    filaIncorrecta=0;
                    pieza1 = (char)tableroCopia[filaIncorrecta][j].charAt(2);
                    pieza2 = (char)tableroCopia[filaIncorrecta][j+1].charAt(2);
                    if (Character.toUpperCase(pieza1) == 'D') {
                            int col= j+2;
                            System.out.println("Jugada ganadora : A" + col +"I");
                            hayJugadaGanadora= true;
                        }
                    if (Character.toUpperCase(pieza2) == 'C') {
                            int col= j+1;
                            System.out.println("Jugada ganadora : A" + col +"I");
                            hayJugadaGanadora= true;
                     }    

                }
                if (filasCorrectas.equals("AC")) {
                    filaIncorrecta=1;
                    pieza1 = (char)tableroCopia[filaIncorrecta][j].charAt(2);
                    pieza2 = (char)tableroCopia[filaIncorrecta][j+1].charAt(2);
                    if (Character.toUpperCase(pieza1) == 'D') {
                            int col= j+2;
                            System.out.println("Jugada ganadora : B" + col +"I");
                            hayJugadaGanadora= true;
                        }
                    if (Character.toUpperCase(pieza2) == 'C') {
                            int col= j+1;
                            System.out.println("Jugada ganadora : B" + col +"I");
                            hayJugadaGanadora= true;
                     }    

                }
            }
        }

     return hayJugadaGanadora;   
    }





    // Método auxiliar para copiar tablero
    private String[][] copiarTablero(String[][] tableroOriginal) {
        String[][] copia = new String[tableroOriginal.length][tableroOriginal[0].length];
        for (int i = 0; i < tableroOriginal.length; i++) {
            for (int j = 0; j < tableroOriginal[0].length; j++) {
                copia[i][j] = tableroOriginal[i][j];
            }
        }
        return copia;
    }

    // Verifica si una fila tiene 3 pares completos CD/DC
    private boolean filaCompleta(String[][] tablero, int fila, char ficha1, char ficha2) {
        int contadorPares = 0;
        for (int j = 0; j <= 4; j += 2) {
            if (tablero[fila][j] != null && tablero[fila][j + 1] != null) {
                char p1 = Character.toUpperCase(tablero[fila][j].charAt(2));
                char p2 = Character.toUpperCase(tablero[fila][j + 1].charAt(2));
                if (p1 == ficha1 && p2 == ficha2) {
                    contadorPares++;
                }
            }
        }
        return contadorPares == 3;
    }
}
