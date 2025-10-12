package programa;
import java.util.Scanner;
import dominio.Sistema;
import dominio.Jugador;
import dominio.Partida;
import java.util.ArrayList;

public class Interfaz {
    private final Sistema sys;
    private Partida juego = new Partida();
    
    
    Scanner in = new Scanner(System.in);
    public Interfaz(Sistema sys) {
        this.sys = sys;
        menu();
    }    
    
    public void menu() {

        int opcion = 0;
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));

        do {
            System.out.println("=====================================");
            System.out.println("   Trabajo desarrollado por: [Rodrigo Demarco(354653), Mauro López(364110)]");
            System.out.println("=====================================");
            System.out.println("1) Registrar un jugador");
            System.out.println("2) Comienzo de partida común");
            System.out.println("3) Continuación de partida");
            System.out.println("4) Mostrar ranking e invictos");
            System.out.println("5) Terminar el programa");
            System.out.print("Seleccione una opción (1-5): ");

            // Validación de entrada
            boolean opcionValida = false;
            while (!opcionValida) {
                if (in.hasNextInt()) {
                    opcion = in.nextInt();
                    in.nextLine(); // limpiar buffer
                    if (opcion >= 1 && opcion <= 5) {
                        opcionValida = true;
                    } else {
                        System.out.print("Opción fuera de rango. Ingrese un número del 1 al 5: ");
                    }
                } else {
                    System.out.print("Entrada inválida. Ingrese un número del 1 al 5: ");
                    in.next(); // descartar entrada incorrecta
                }
            }

            // Manejo del menú con switch-case
            switch (opcion) {
                case 1:
                    System.out.println("Registrar jugador seleccionado.");
                    registrarJugador();
                    break;

                case 2:
                    System.out.println("Comienzo de partida común seleccionado.");
                    // Lógica de partida común
                    imprimirListaJugadoresRegistrados();
                    jugadoresSeleccionados();
                    
                    empiezaJuego();
                    
                    //X Termina y pierde
                    // H Brinda ayuda
                    // B Se incluyen los titulos en los bordes
                    // N no incluye bordes en tablero
                    // T Confirmacion y empate
                    
                    
                
                    
                    break;

                case 3:
                    System.out.println("Continuación de partida seleccionado.");
                    // Lógica de continuación de partida
                    // Pedir jugadores y secuencia de movimientos
                    break;

                case 4:
                    System.out.println("Mostrar ranking e invictos seleccionado.");
                    // Lógica para ranking e invictos
                    // Ordenar jugadores y mostrar listas
                    break;

                case 5:
                    System.out.println("Terminando el programa...");
                    break;

                default:
                    // Este caso no debería ocurrir gracias a la validación
                    System.out.println(" Opción no válida.");
                    break;
            }

            System.out.println(); // separación visual

        } while (opcion != 5);

        in.close();
    }

    public boolean jugadorRegistrado(String unNombre){
        boolean existe = false;
        for(int i = 0; i < sys.getListaJugadores().size() && !existe; i++){
            Jugador jugador = sys.getListaJugadores().get(i);
            if(jugador.getNombre().equals(unNombre)){
                existe = true;
            }
        
        }
        return existe;
    }
    
    public void registrarJugador(){
        System.out.println("Ingrese el nombre del jugador a registrar");
        String nombre = in.nextLine();
    
        if(jugadorRegistrado(nombre)){
            System.out.println("El jugador ingresado ya existe");
        }else{
            System.out.println("Ingrese la edad del jugador:");  
            int edad = in.nextInt();
            in.nextLine(); // limpiar buffer            
            
            Jugador nuevoJugador = new Jugador(nombre,edad);
            sys.registrarJugador(nuevoJugador);            
            System.out.println("Jugador registrado");
        }    
    }
    
    public void imprimirListaJugadoresRegistrados(){
        ArrayList<Jugador>jugadoresRegistrados = sys.getListaJugadores();
        System.out.println("La lista de jugadores registrados es:");
        
        for(int i = 0; i < jugadoresRegistrados.size(); i++){
            String nombre = jugadoresRegistrados.get(i).getNombre();
            int numero = jugadoresRegistrados.get(i).getNumero();
            
            System.out.println("Jugador"+ " - " + numero + " " + nombre);
        }
        
    }
 
    public void jugadoresSeleccionados(){
        System.out.println("Seleccione dos jugadores para comenzar la partida:");    
        System.out.println("Indique el numero del primer jugador:");    
        int jugador1 = in.nextInt();
        in.nextLine(); // limpiar buffer

        System.out.println("Indique el numero del segundo jugador:");    
        int jugador2 = in.nextInt();
        in.nextLine(); // limpiar buffer
        
        Jugador jugadorNumeroUno = sys.getListaJugadores().get(jugador1 - 1);
        Jugador jugadorNumeroDos = sys.getListaJugadores().get(jugador2 - 1);
          
        System.out.println("Jugadores seleccionados: " + jugadorNumeroUno.getNombre() + " " + jugadorNumeroDos.getNombre());
        
        juego.setJugadorPartida(sys.getListaJugadores().get(jugador1-1));
        juego.setJugadorPartida(sys.getListaJugadores().get(jugador2-1));       
    }
    
    public void empiezaJuego(){
        System.out.println("Comenzando partida....");
        System.out.println("Ingrese la accion a realizar: ");
        String accion = in.nextLine();
        
        juego.setPartidaActiva();
        
        while(juego.getPartidaActiva()){

                   
            switch (accion.toUpperCase()) {
                
            case "X":
                System.out.println("Fin del juego - Pierde");
                //Metodo en Partida que controle esto

                juego.setPartidaActiva();
                break;
            case "H":
                System.out.println("Brinda ayuda");
                //Metodo en Partida que controle esto            
                break;

            case "B":
                System.out.println("Bordes en los titulos");
                //Metodo en Partida que controle esto            
                break;

            case "N":
                System.out.println("Sin bordes en los titulos");
                //Metodo en Partida que controle esto            
                 break;

            case "T":
                System.out.println("Confirmacion y empate");
                //Metodo en Partida que controle esto    
                juego.setPartidaActiva();
                break;


            default:
                //Validar jugada           
                if(juego.jugadaValida(accion)){
                    //Logica de jugada
                    
                    //Cambio de jugador.
                System.out.println("Ingrese una nuega jugada:");
                
                }else{
                System.out.println("Ingrese una jugada valida:");

                }
            } 

            accion = in.nextLine();
       
        if(!juego.getPartidaActiva()){
            //La logica del juego terminado iria aca- ganadores etc.
            System.out.println("Juego terminado, el ganador es x");
        }  
            
            
            
        }
        
                

         

        
    }
        
}
