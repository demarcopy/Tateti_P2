/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package obligatorio1;
import java.util.Scanner;

/**
 *
 * @author mauro
 */
import java.util.Scanner;

public class Obligatorio1 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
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
                    // Lógica de registro
                    break;

                case 2:
                    System.out.println("Comienzo de partida común seleccionado.");
                    // Lógica de partida común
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
}
