// Trabajo desarrollado por: [Rodrigo Demarco(354653), Mauro López(364110)]
package dominio;

public class Jugador implements Comparable<Jugador>{
    private String nombre;
    private int edad;
    private int numero;
    private boolean invicto;
    private int victorias;
    
    public Jugador(String unNombre, int unaEdad){
        this.nombre = unNombre;
        this.edad = unaEdad;
        this.invicto = true;
        this.victorias = 0;
    }
       
    public String getNombre(){
        return this.nombre;
    }
    public int getEdad(){
        return this.edad;
    }
    public int getNumero(){
        return this.numero;
    }
    public boolean getInvicto(){
        return this.invicto;
    }
    public int getVictorias(){
        return this.victorias;
    }  
    public void setNombre(String unNombre){
        this.nombre = unNombre;
    }
    public void setEdad(int unaEdad){
        this.edad = unaEdad;
    }    
    public void setNumero(int unNumero){
        this.numero = unNumero;
    }
    public void pierdeInvicto(){
        this.invicto = false;
    }
    public void setVictoria() {
        this.victorias++;
    }
      
    @Override
    public int compareTo(Jugador otroJugador) {
        return this.nombre.compareTo(otroJugador.getNombre());
    }   
}
