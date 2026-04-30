package b2_3;

import java.io.*;
import java.util.Scanner;

public class More {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        String rutaFichero = "src/b2_3/ficheroprueba.txt";


        try (BufferedReader in = new BufferedReader(new FileReader(rutaFichero))) {
            String linea;
            int contador = 0;



            while ((linea = in.readLine()) != null) {
                System.out.println(linea);
                contador++;

                if (contador == 24) {
                    System.out.println("Pulsa intro para continuar");
                    reader.nextLine();
                    contador = 0;
                }
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}