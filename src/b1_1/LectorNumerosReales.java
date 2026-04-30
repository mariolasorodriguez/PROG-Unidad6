package b1_1;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class LectorNumerosReales {
    public static void main() {

        String rutaFichero = "src/b1_1/NumerosReales.txt";
        double suma = 0;
        int contador = 0;

        try (Scanner lector = new Scanner(new FileReader(rutaFichero))) {

            while (lector.hasNextDouble()) {
                double numero = lector.nextDouble();
                suma += numero;
                contador++;
            }

            if (contador > 0) {
                double media = suma / contador;
                System.out.println("Resultados del análisis:");
                System.out.println("-------------------------");
                System.out.println("Suma total: " + suma);
                System.out.println("Media aritmética: " + media);
                System.out.println("Números leidos: " + contador);
            } else {
                System.out.println("El fichero no contiene números reales válidos.");
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}
