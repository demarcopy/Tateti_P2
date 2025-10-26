package dominio;

import java.util.Scanner;

public class Tablero {
    private static String [][] tableroPartida;
    private int filas = 3;   // cantidad de casilleros verticales
    private int columnas = 6; // cantidad de casilleros horizontales
    private int alto = 3;    // altura de cada casillero
    private int ancho = 2;   // ancho de cada casillero   
    private boolean bordes = false;
    private static String[][] tableroJugadas;
    
    
    public Tablero() {
        tableroPartida = new String[13][19]; // tamaño fijo según alto y ancho
        tableroJugadas = new String[3][6];
    }  
    
    public String[][] getTablero(){
        return this.tableroPartida;
    }
    
    public static String[][] getTableroJugadas(){
        return tableroJugadas;
    }
    
    public boolean getBordes(){
        return this.bordes;
    }
    
    public void setBordes(boolean conBordes){
        this.bordes = conBordes;
    }
    
    public String[][] generarTablero() {
        for (int i = 0; i < tableroPartida.length; i++) {
            for (int j = 0; j < tableroPartida[0].length; j++) {
                if (i % (alto + 1) == 0 && j % (ancho + 1) == 0) {
                    tableroPartida[i][j] = "+";  // esquina
                } else if (i % (alto + 1) == 0) {
                    tableroPartida[i][j] = "-";  // línea horizontal
                } else if (j % (ancho + 1) == 0) {
                    tableroPartida[i][j] = "|";  // línea vertical
                } else {
                    tableroPartida[i][j] = " ";  // espacio vacío
                }
            }
        }
        return tableroPartida;
    }
      
    public void mostrarTablero(boolean conBordes) {
        int filas = tableroPartida.length;
        int columnas = tableroPartida[0].length;
        int anchoCelda = 4; // ancho fijo para printf

        if(conBordes){
            // === Encabezado con números ===
           System.out.print("    "); // margen izquierdo
           for (int j = 0; j < columnas; j++) {
               if (j % (ancho + 1) == ancho / 2) {
                   System.out.printf("%-" + anchoCelda + "d", (j / (ancho + 1)) + 1);
               } else {
                   System.out.printf("%-" + anchoCelda + "s", "");
               }
           }
           System.out.println();

           // === Filas del tablero ===
           for (int i = 0; i < filas; i++) {
               // Mostrar letra solo en el centro vertical de cada bloque de celda
               if (i % (alto + 1) == alto / 2) {
                   char letra = (char) ('A' + (i / (alto + 1)));
                   System.out.printf(" %-2s", letra);
               } else {
                   System.out.print("   ");
               }

               // Mostrar contenido del tablero con ancho fijo
               for (int j = 0; j < columnas; j++) {
                   System.out.printf("%-4s", tableroPartida[i][j]);
               }
               System.out.println();
           }
        }else{
            for (int i = 0; i < tableroPartida.length; i++) {
                for (int j = 0; j < tableroPartida[0].length; j++) {
                     System.out.printf("%-4s", tableroPartida[i][j]); 
                }
            System.out.println(); 
            }  
        }   

        }
    
    public void limpiarMatrizJugadas() {
        for (int i = 0; i < tableroJugadas.length; i++) {
            for (int j = 0; j < tableroJugadas[0].length; j++) {
                tableroJugadas[i][j] = null; // o "" si preferís vacío en vez de null
            }
        }
    }    

    // ===================== Métodos para agregar fichas =====================
    public void agregarFichaBlanca(String codigo) {
        dibujarFicha(codigo, "○");
    }
    
    public void agregarFichaNegra(String codigo) {
        dibujarFicha(codigo, "●");
    }
    
    private void dibujarFicha(String codigo, String simbolo) {
        if (codigo.length() != 3) return;//tendriamos que retornar un mensaje de error?
        
        // Fila: A=0, B=1, C=2
        char filaChar = Character.toUpperCase(codigo.charAt(0));
        int filaCelda = filaChar - 'A';//Si se ingresa un caracter distinto a A, B o C deberia dar mensaje de error y pedir jugada nuevamente
        
        
        // Columna: '1'-'6' -> 0-5
        int colCelda = Character.getNumericValue(codigo.charAt(1)) - 1;// Si no esta entre 1 y 6 deberia dar mensaje de error y pedir jugada nuevamente
        
        // Orientación: C o D
        char orient = Character.toUpperCase(codigo.charAt(2));// Si no es C o D deberia dar mensaje de error y pedir jugada nuevamente
        boolean reflejada = orient == 'D';
        
        int filaInicio = filaCelda * (alto + 1) + 1;
        int colInicio = colCelda * (ancho + 1) + 1;
        int centro = (ancho) / 2;
        
        for (int k = 0; k < alto; k++) {
            int filaReal = filaInicio + k;
            int colReal;

            if ((reflejada && k == 1) || (!reflejada && k != 1)) {
            // Cuando está reflejada y es la fila del medio
            // o cuando no está reflejada y NO es la fila del medio
            colReal = colInicio + 1;
            } else {
            // En los otros casos
            colReal = colInicio;
            }

    tableroPartida[filaReal][colReal] = simbolo;
}

    }

    public void agregarEnMatrizJugadas(String codigo, Jugador jugadorTurno){
        char filaChar = Character.toUpperCase(codigo.charAt(0));        
        int filaCelda = filaChar - 'A';//Si se ingresa un caracter distinto a A, B o C deberia dar mensaje de error y pedir jugada nuevamente      
        // Columna: '1'-'6' -> 0-5
        int colCelda = Character.getNumericValue(codigo.charAt(1)) - 1;// Si no esta entre 1 y 6 deberia dar mensaje de error y pedir jugada nuevamente        
        this.tableroJugadas[filaCelda][colCelda] = codigo + jugadorTurno.getNombre(); 
    }
    
    public boolean celdaYaOcupada(String codigo){
        boolean celdaOcupada = false;
        char filaChar = Character.toUpperCase(codigo.charAt(0));        
        int filaCelda = filaChar - 'A';//Si se ingresa un caracter distinto a A, B o C deberia dar mensaje de error y pedir jugada nuevamente      
        // Columna: '1'-'6' -> 0-5
        int colCelda = Character.getNumericValue(codigo.charAt(1)) - 1;// Si no esta entre 1 y 6 deberia dar mensaje de error y pedir jugada nuevamente    
        if(tableroJugadas[filaCelda][colCelda] != null){
            celdaOcupada = true;
        }    
        
        return celdaOcupada;
        
    }

    public boolean jugadorCeldaValido(String codigo, Jugador unJugador){
        char filaChar = Character.toUpperCase(codigo.charAt(0));        
        int filaCelda = filaChar - 'A';//Si se ingresa un caracter distinto a A, B o C deberia dar mensaje de error y pedir jugada nuevamente      
        // Columna: '1'-'6' -> 0-5
        int colCelda = Character.getNumericValue(codigo.charAt(1)) - 1;// Si no esta entre 1 y 6 deberia dar mensaje de error y pedir jugada nuevamente                
        String contenido = tableroJugadas[filaCelda][colCelda];
        return contenido.substring(3).equals(unJugador.getNombre());
    }

    public void limpiarFicha(String codigo){
        char filaChar = Character.toUpperCase(codigo.charAt(0));        
        int filaCelda = filaChar - 'A';//Si se ingresa un caracter distinto a A, B o C deberia dar mensaje de error y pedir jugada nuevamente      
        // Columna: '1'-'6' -> 0-5
        int colCelda = Character.getNumericValue(codigo.charAt(1)) - 1;// Si no esta entre 1 y 6 deberia dar mensaje de error y pedir jugada nuevamente  
        
        int filaInicio = filaCelda * (alto + 1) + 1;
        int colInicio = colCelda * (ancho + 1) + 1;      
        for(int i = 0; i < alto; i++){
            for(int j = 0; j < ancho; j++){
                int filaReal = filaInicio + i;
                int colReal = colInicio + j;
                tableroPartida[filaReal][colReal] = " ";
            }
        }           
    }
    
    public void invertirCelda(String codigo, Jugador unJugador, String color){
        char filaChar = Character.toUpperCase(codigo.charAt(0));        
        int filaCelda = filaChar - 'A';//Si se ingresa un caracter distinto a A, B o C deberia dar mensaje de error y pedir jugada nuevamente      
        // Columna: '1'-'6' -> 0-5
        int colCelda = Character.getNumericValue(codigo.charAt(1)) - 1;// Si no esta entre 1 y 6 deberia dar mensaje de error y pedir jugada nuevamente  
        String jugadaIngresada;      
        limpiarFicha(codigo);             
        char fichaActual = this.tableroJugadas[filaCelda][colCelda].charAt(2);       
        String nuevaJugada;      
        if (fichaActual == 'C') {
            nuevaJugada = "" + filaChar + codigo.charAt(1) + "D";
        } else {
            nuevaJugada = "" + filaChar + codigo.charAt(1) + "C";
        }
        if(color.equals("Blanco")){
            agregarFichaBlanca(nuevaJugada);
        }else{
            agregarFichaNegra(nuevaJugada);
        }            
        this.tableroJugadas[filaCelda][colCelda] = nuevaJugada+unJugador.getNombre();  
    }
    
    public void mostrarMatrizJugadas() {
        System.out.println("\n=== MATRIZ DE JUGADAS ===");
        for (int i = 0; i < tableroJugadas.length; i++) {
            for (int j = 0; j < tableroJugadas[i].length; j++) {
                String valor = tableroJugadas[i][j];
                if (valor == null) {
                    System.out.print("[    ] "); // celda vacía
                } else {
                    System.out.print("[" + valor + "] ");
                }
            }
            System.out.println();
        }
    }
    
    
   // ===================== Métodos para cargar partida =====================
    public void cargarTablero(Jugador jugadorUno, Jugador jugadorDos){
        String[][] tableroJugadas = Tablero.getTableroJugadas();
        int largoJugadas = tableroJugadas.length * tableroJugadas[0].length;
        Scanner in = new Scanner(System.in);
        
        System.out.println("Ingrese el codigo de la jugada completa: Separada por espacios");
        String codigoEntrada = in.nextLine();
        String[] codigos = codigoEntrada.split(" ");
        boolean jugadorBlanco = true;  
        for(int i = 0; i < codigos.length; i++){        

            System.out.println(codigos[i]);
            
            if(jugadorBlanco){
                agregarFichaBlanca(codigos[i]);
                agregarEnMatrizJugadas(codigos[i], jugadorUno);
                jugadorBlanco = !jugadorBlanco;
                mostrarTablero(this.getBordes());
            
            }else{
                agregarFichaNegra(codigos[i]);
                agregarEnMatrizJugadas(codigos[i], jugadorDos); 
                jugadorBlanco = !jugadorBlanco;
                mostrarTablero(this.getBordes());
            
            }
            
        }
        
        

    }

    
}
