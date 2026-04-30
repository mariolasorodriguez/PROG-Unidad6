package b1_4;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class GuardaCadenas {
    public static void main(String[] args) {

        String rutaFichero = "src/b1_4/cadenas.txt";
        Scanner reader = new Scanner(System.in);

        System.out.println("Introduce cadenas de texto (escribe 'fin' para terminar):");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaFichero))) {

            while (true) {
                System.out.print("> ");
                String cadena = reader.nextLine();

                if (cadena.equalsIgnoreCase("fin")) {
                    System.out.println("Fichero guardado correctamente.");
                    break;
                }

                bw.write(cadena);
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error al escribir en el fichero: " + e.getMessage());
        } finally {
            reader.close();
        }
    }
}