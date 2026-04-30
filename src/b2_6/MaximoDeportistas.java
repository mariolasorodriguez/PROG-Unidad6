package b2_6;

import java.io.*;

public class MaximoDeportistas {
    public static void main(String[] args) {

        String archivo = "src/b2_6/deportistas.txt";
        String nombreMayorEdad     = "";
        String nombreMayorPeso     = "";
        String nombreMayorEstatura = "";
        int    mayorEdad     = -1;
        double mayorPeso     = -1;
        double mayorEstatura = -1;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            br.readLine();

            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] partes   = linea.split(";");
                String nombre     = partes[0].trim();
                int    edad      = Integer.parseInt(partes[1].trim());
                double peso      = Double.parseDouble(partes[2].trim());
                double estatura  = Double.parseDouble(partes[3].trim());
                if (edad > mayorEdad) {
                    mayorEdad = edad;
                    nombreMayorEdad = nombre;
                }
                if (peso > mayorPeso) {
                    mayorPeso = peso;
                    nombreMayorPeso = nombre;
                }
                if (estatura > mayorEstatura) {
                    mayorEstatura = estatura;
                    nombreMayorEstatura = nombre;
                }
            }
            System.out.println("Mayor edad: " + nombreMayorEdad + " (" + mayorEdad + " años)");
            System.out.println("Mayor peso: " + nombreMayorPeso + " (" + mayorPeso + " kg)");
            System.out.println("Mayor estatura: " + nombreMayorEstatura + " (" + mayorEstatura + " m)");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error de formato: " + e.getMessage());
        }
    }
}