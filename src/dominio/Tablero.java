package dominio;

public class Tablero {
    private static String [][] tableroPartida;
    private int filas = 3;   // cantidad de casilleros verticales
    private int columnas = 6; // cantidad de casilleros horizontales
    private int alto = 3;    // altura de cada casillero
    private int ancho = 2;   // ancho de cada casillero   
    private boolean bordes = false;
    
    
    public Tablero() {
        tableroPartida = new String[13][19];

    }  
    
    public String[][] getTablero(){
        return this.tableroPartida;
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
    
    
    public void mostrarTablero() {
        if(this.bordes){  
            for (int i = 0; i < tableroPartida.length; i++) {
                for (int j = 0; j < tableroPartida[0].length; j++) {
                    System.out.print(tableroPartida[i][j]);
                }
                System.out.println(); 
            }            
        }else{
            for (int i = 0; i < tableroPartida.length; i++) {
                for (int j = 0; j < tableroPartida[0].length; j++) {
                    System.out.print(tableroPartida[i][j]);
                }
                System.out.println();
            }              
        }
        

    }

    
    
}
