package b1_3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LectorAlumnos {
    public static void main(String[] args) {

        String rutaFichero = "src/b1_3/Alumnos.txt";
        int    sumaEdades = 0;
        double sumaEstaturas = 0.0;
        int    contador = 0;

        System.out.println("Nombres de los alumnos:");

        try (BufferedReader br = new BufferedReader(new FileReader(rutaFichero))) {

            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;

                String[] partes = linea.split(" ");
                if (partes.length < 3) continue;

                String nombre   = partes[0];
                int    edad    = Integer.parseInt(partes[1]);
                double estatura = Double.parseDouble(partes[2]);

                System.out.println(nombre);
                sumaEdades    += edad;
                sumaEstaturas += estatura;
                contador++;
            }

        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
            return;
        } catch (NumberFormatException e) {
            System.out.println("Error de formato en el fichero: " + e.getMessage());
            return;
        }

        if (contador > 0) {
            System.out.println("\n=== Estadísticas ===");
            System.out.println("Media de edad    : " + (double) sumaEdades / contador);
            System.out.println("Media de estatura: " + sumaEstaturas / contador);
        } else {
            System.out.println("No se encontraron alumnos en el fichero.");
        }
    }
}