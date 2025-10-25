package programa;
import java.util.Scanner;
import dominio.Sistema;
import dominio.Jugador;
import dominio.Partida;
import dominio.Tablero;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Interfaz {
    private final Sistema sys;
    private Partida juego = new Partida();
    private Tablero tablero = new Tablero();
    
    
    Scanner in = new Scanner(System.in);
    public Interfaz(Sistema sys) {
        this.sys = sys;
        menu();
        tablero.generarTablero();
        tablero.mostrarTablero(tablero.getBordes());        
    }    
    
    public void menu() {
        int opcion = 0;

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
                    Jugador nuevoJugador = new Jugador("Mauro",25);
                    sys.registrarJugador(nuevoJugador);
                    Jugador nuevoJugador2 = new Jugador("Rodrigo",25);
                    sys.registrarJugador(nuevoJugador2);
                    
                    if (validarCantidadJugadores()) {
                    System.out.println("Comienzo de partida común seleccionado.");
                    // Lógica de partida común
                    
                    imprimirListaJugadoresRegistrados();
                    Jugador [] jugadoresPartida = jugadoresSeleccionados();
 
                    juego.empiezaJuego(jugadoresPartida[0], jugadoresPartida[1],tablero, true);                  
                    break; 
                    }
                    else{
                        System.out.println("Para comenzar una partida debe haber al menos dos jugadores registrados");  
                        break; 
                    }
                    
                case 3:
                    System.out.println("Continuación de partida seleccionado.");
                    // Lógica de continuación de partida
                    // Pedir jugadores y secuencia de movimientos
                    //Jugador nuevoJugador3 = new Jugador("Mauro",25);                    
                    //sys.registrarJugador(nuevoJugador3);
                    //Jugador nuevoJugador4 = new Jugador("Rodrigo",25);
                    //sys.registrarJugador(nuevoJugador4);
                    imprimirListaJugadoresRegistrados();
                    Jugador [] jugadoresPartidaGuardada = jugadoresSeleccionados();
                    
                    juego.empiezaJuego(jugadoresPartidaGuardada[0], jugadoresPartidaGuardada[1],tablero, false);
                    
                    
                    /*
                    tablero.generarTablero();
                    tablero.cargarTablero(jugadoresPartidaGuardada[0], jugadoresPartidaGuardada[1]);
                    */
                    
                    
                    
                    break;

                case 4:
                    System.out.println();
                    System.out.println("Mostrar ranking e invictos seleccionado.");
                    sys.mostrarJugadoresMasVictorias();
                    sys.mostrarJugadoresInvictos();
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
    
    public boolean edadValida(int unaEdad){
        return unaEdad >= 1 && unaEdad <= 120;
    }
        
    public void registrarJugador(){
        System.out.println("Ingrese el nombre del jugador a registrar");
        String nombre = in.nextLine();
    
        if(jugadorRegistrado(nombre)){
            System.out.println("El jugador ingresado ya existe");
        }else{
            System.out.println("Ingrese la edad del jugador (1-120)");  
            int edad = in.nextInt();
            in.nextLine(); // limpiar buffer   
            while(!edadValida(edad)){
                System.out.println("Ingrese una edad valida.");
                edad = in.nextInt();
                in.nextLine(); // limpiar buffer    
            }
            Jugador nuevoJugador = new Jugador(nombre,edad);
            sys.registrarJugador(nuevoJugador);            
            System.out.println("Jugador registrado");        
 

        }    
    }
    
    public void imprimirListaJugadoresRegistrados(){
        ArrayList<Jugador>jugadoresRegistrados = sys.getListaJugadores();
        System.out.println("La lista de jugadores registrados es:\n");
        
        for(int i = 0; i < jugadoresRegistrados.size(); i++){
            String nombre = jugadoresRegistrados.get(i).getNombre();
            int numero = jugadoresRegistrados.get(i).getNumero();
            
            System.out.println(numero + " - " + nombre);
        }
        
    }
 
    public Jugador[] jugadoresSeleccionados(){
        Jugador[] jugadoresSeleccionados= new Jugador[2];
        
        boolean primerJugadorValido = false;
        boolean segundoJugadorValido = false;
        
        int jugador1 = 0; // declaradas al inicio
        int jugador2 = 0;
        
        System.out.println("\nSeleccione dos jugadores para comenzar la partida:");   
        
        //Primer Jugador
        while(!primerJugadorValido){
            System.out.println("Indique el numero del primer jugador:");  
            try{    
                jugador1 = in.nextInt();
                in.nextLine(); // limpiar buffer
                while (jugador1 < 1 || jugador1 > sys.getListaJugadores().size()) {
                    System.out.println("Ese numero no esta en la lista de jugadores\nIndique el numero del primer jugador:");
                    jugador1 = in.nextInt();
                    in.nextLine(); // limpiar buffer
                }    
                 primerJugadorValido = true;
            } catch(InputMismatchException  e){
            System.out.println("Debe ingresar un número entero.");
            in.nextLine(); // limpiar buffer
            }
        }
        
        Jugador jugadorNumeroUno = sys.getListaJugadores().get(jugador1 - 1);
        jugadoresSeleccionados[0] = jugadorNumeroUno;
        
        
        
        //Segundo Jugador  
        while(!segundoJugadorValido){
            System.out.println("Indique el numero del segundo jugador:");          
            try{
                jugador2 = in.nextInt();
                in.nextLine(); // limpiar buffer
                while (jugador2 < 1 || jugador2 > sys.getListaJugadores().size()) {
                    System.out.println("Ese numero no esta en la lista de jugadores\nIndique el numero del segundo jugador:");
                    jugador2 = in.nextInt();
                    in.nextLine(); // limpiar buffer                                           
                }
                while (jugador2==jugador1) {
                    System.out.println("El segundo jugador no puede ser el mismo que el primero\nIndique el numero del segundo jugador:");
                    jugador2 = in.nextInt();
                    in.nextLine(); // limpiar buffer
                }
                 segundoJugadorValido = true;          
            } catch(InputMismatchException  e){
            System.out.println("Debe ingresar un número entero.");
            in.nextLine(); // limpiar buffer
            }
        
        }
        
        Jugador jugadorNumeroDos = sys.getListaJugadores().get(jugador2 - 1);
        jugadoresSeleccionados[1] = jugadorNumeroDos;

          
        System.out.println("Jugadores seleccionados: \nJugador 1-" + jugadorNumeroUno.getNombre() + " juega con fichas blancas\nJugador 2-" + jugadorNumeroDos.getNombre()+ " juega con fichas negras");
        
        juego.setJugadorPartida(sys.getListaJugadores().get(jugador1-1));
        juego.setJugadorPartida(sys.getListaJugadores().get(jugador2-1));
        
        return jugadoresSeleccionados;
    }
    
    
    public boolean validarCantidadJugadores(){
        boolean cantidadValida= false;
        if (sys.getListaJugadores().size()>=2) {
            cantidadValida= true;
        }
        return cantidadValida;
    }

}


