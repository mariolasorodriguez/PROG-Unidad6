package b1_5;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class GuardaDatos {
    public static void main(String[] args) {

        String rutaFichero = "src/b1_5/datos.txt";
        Scanner reader = new Scanner(System.in);

        System.out.print("Introduce tu nombre: ");
        String nombre = reader.nextLine().trim();

        System.out.print("Introduce tu edad: ");
        String edadStr = reader.nextLine().trim();

        try {
            int edad = Integer.parseInt(edadStr);

            try (BufferedWriter bw = new BufferedWriter(
                    new FileWriter(rutaFichero, true))) {

                bw.write(nombre + " " + edad);
                bw.newLine();
                System.out.println("Datos guardados en " + rutaFichero);
            }

        } catch (NumberFormatException e) {
            System.out.println("Edad no válida.");
        } catch (IOException e) {
            System.out.println("Error al escribir: " + e.getMessage());
        } finally {
            reader.close();
        }
    }
}