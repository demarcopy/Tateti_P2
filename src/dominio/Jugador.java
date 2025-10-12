package dominio;

public class Jugador implements Comparable<Jugador>{
    private String nombre;
    private int edad;
    private int numero;
    
    public Jugador(String unNombre, int unaEdad){
        this.nombre = unNombre;
        this.edad = unaEdad;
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
    
    public void setNombre(String unNombre){
        this.nombre = unNombre;
    }
    public void setEdad(int unaEdad){
        this.edad = unaEdad;
    }    
    public void setNumero(int unNumero){
        this.numero = unNumero;
    }
    
    
    @Override
    public int compareTo(Jugador otroJugador) {
        return this.nombre.compareTo(otroJugador.getNombre());
    }
    
}
