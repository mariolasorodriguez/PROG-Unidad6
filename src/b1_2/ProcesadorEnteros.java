package b1_2;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ProcesadorEnteros {

    public static void main(String[] args) {
        int suma = 0;
        int contador = 0;

        try (Scanner lector = new Scanner(new FileReader("src/b1_2/Enteros.txt"))) {
            while (lector.hasNextInt()) {
                int numero = lector.nextInt();
                suma += numero;
                contador++;
            }

            if (contador > 0) {
                double media = (double) suma / contador;
                System.out.println("Suma total: " + suma);
                System.out.printf("Media aritmética: %.2f%n", media);
            } else {
                System.out.println("No se encontraron números enteros.");
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
