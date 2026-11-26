/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problematica.pkg4;

/**
 *
 * @author SALASC
 */
public class Problematica4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        int n = 1;
        int denominador;

        double termino;

        String serie = "";

        while (n <= 8) {

            denominador = (2 * n) - 1;

            termino = 1.0 / denominador;

            if (n % 2 == 0) {
                termino = -termino;
                serie += " - 1/" + denominador;
            } else {
                if (n == 1) {
                    serie += "1/" + denominador;
                } else {
                    serie += " + 1/" + denominador;
                }
            }

            n++;
        }

        System.out.println("Serie de fracciones:" + serie);

    }
}
