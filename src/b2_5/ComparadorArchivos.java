package b2_5;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ComparadorArchivos {

    public static void main(String[] args) {

        String rutaFichero1 = "src/b2_5/fichero1.txt";
        String rutaFichero2 = "src/b2_5/fichero2.txt";

        compararFicheros(rutaFichero1, rutaFichero2);
    }

    private static void compararFicheros(String ruta1, String ruta2) {
        try (Scanner sc1 = new Scanner(new FileReader(ruta1));
             Scanner sc2 = new Scanner(new FileReader(ruta2))) {

            int numLinea = 1;

            while (sc1.hasNextLine() && sc2.hasNextLine()) {
                String linea1 = sc1.nextLine();
                String linea2 = sc2.nextLine();

                if (!linea1.equals(linea2)) {
                    imprimirDiferencia(linea1, linea2, numLinea);
                    return;
                }
                numLinea++;
            }

            if (sc1.hasNextLine() || sc2.hasNextLine()) {
                System.out.println("Los ficheros son distintos.");
                System.out.println("La primera diferencia se encuentra en la línea " + numLinea + ", carácter 1 (un fichero es más largo que el otro).");
            } else {
                System.out.println("Los ficheros son iguales.");
            }

        } catch (IOException e) {
            System.out.println("Error al leer los ficheros: " + e.getMessage());
        }
    }

    private static void imprimirDiferencia(String linea1, String linea2, int numLinea) {
        System.out.println("Los ficheros son distintos.");

        int longitudMinima = Math.min(linea1.length(), linea2.length());

        for (int i = 0; i < longitudMinima; i++) {
            if (linea1.charAt(i) != linea2.charAt(i)) {
                System.out.println("La primera diferencia se encuentra en la línea " + numLinea + ", carácter " + (i + 1) + ".");
                return;
            }
        }

        // Si llegan hasta aquí, una línea es subcadena de la otra
        System.out.println("La primera diferencia se encuentra en la línea " + numLinea + ", carácter " + (longitudMinima + 1) + ".");
    }
}