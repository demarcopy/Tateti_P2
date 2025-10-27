// Trabajo desarrollado por: [Rodrigo Demarco(354653), Mauro López(364110)]
package programa;

import dominio.Sistema;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

public class Inicio {
    public static void main(String[]args){    
        try {
            System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8.name()));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }    
        Sistema sys = new Sistema();
        Interfaz interfaz = new Interfaz(sys);
    }        
}
