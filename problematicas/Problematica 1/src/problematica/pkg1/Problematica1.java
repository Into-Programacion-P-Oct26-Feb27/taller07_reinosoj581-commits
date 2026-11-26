/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problematica.pkg1;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author SALASC
 */
public class Problematica1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        String nombre;
        String posicion;
        String continuar = "Si";

        int edad;
        int contador = 0;
        int sumaEdades = 0;

        double estatura;
        double sumaEstaturas = 0;

        
        String listaJugadores = "";
        String listaEdades = "";

        while (continuar.equalsIgnoreCase("Si")) {

            System.out.println("\nREGISTRO DE JUGADORES ");

            System.out.print("Ingrese el nombre del jugador: ");
            nombre = entrada.nextLine();

            System.out.print("Ingrese la posicion del jugador: ");
            posicion = entrada.nextLine();

            System.out.print("Ingrese la edad: ");
            edad = entrada.nextInt();

            System.out.print("Ingrese la estatura: ");
            estatura = entrada.nextDouble();
            entrada.nextLine();

            
            listaJugadores += nombre + " - " + posicion
                    + " - Edad: " + edad
                    + " - Estatura: " + estatura + " m\n";

            listaEdades += edad + "\n";

            sumaEdades += edad;
            sumaEstaturas += estatura;
            contador++;

            System.out.print("\n¿Desea ingresar otro jugador? (Si/No): ");
            continuar = entrada.nextLine();
        }

       
        System.out.println("\nINFORME DE JUGADORES");

        if (contador > 0) {

            System.out.println("\nLISTA DE JUGADORES:");
            System.out.println(listaJugadores);

            System.out.println("LISTA DE EDADES:");
            System.out.println(listaEdades);

            double promedioEdades = (double) sumaEdades / contador;
            double promedioEstaturas = sumaEstaturas / contador;

            System.out.println("Total de jugadores: " + contador);
            System.out.println("Promedio de edades: " + promedioEdades);
            System.out.println("Promedio de estaturas: "
                    + promedioEstaturas + " m");

        } else {
            System.out.println("No se registraron jugadores.");
        }

      
    }
    
    
}
