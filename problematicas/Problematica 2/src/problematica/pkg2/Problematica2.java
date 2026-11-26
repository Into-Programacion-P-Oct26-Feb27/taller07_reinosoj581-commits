/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problematica.pkg2;

/**
 *
 * @author SALASC
 */
public class Problematica2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        int n = 1;
        int resultado;

        String serie = "";

        while (n <= 10) {

            resultado = n * (n + 1);

            serie += resultado + " ";

            n++;
        }

        System.out.println("SERIE NUMERICA:");
        System.out.println(serie);
    }
    
}
