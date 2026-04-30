package b2_1;

import java.io.*;

public class ContadorCarta {
    public static void main(String[] args) {

        String rutaFichero = "src/b2_1/carta.txt";
        long numCaracteres = 0;
        long numLineas     = 0;
        long numPalabras   = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(rutaFichero))) {

            String linea;
            while ((linea = br.readLine()) != null) {
                numLineas++;
                numCaracteres += linea.length() + 1;

                if (!linea.trim().isEmpty()) {
                    String[] palabras = linea.trim().split(" ");
                    numPalabras += palabras.length;
                }
            }

        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
            return;
        }

        System.out.println("=== Análisis de carta.txt ===");
        System.out.println("Caracteres: " + numCaracteres);
        System.out.println("Líneas    : " + numLineas);
        System.out.println("Palabras  : " + numPalabras);
    }
}
