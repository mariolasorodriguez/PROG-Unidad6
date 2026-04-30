package b2_2;

import java.io.*;
import java.util.*;

public class LibroFirmas {

    private static final String FICHERO = "src/b2_2/firmas.txt";

    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== Libro de Firmas ===");
            System.out.println("1. Mostrar firmas");
            System.out.println("2. Insertar nombre");
            System.out.println("3. Salir");
            System.out.print("Opción: ");

            try { opcion = Integer.parseInt(reader.nextLine().trim()); }
            catch (NumberFormatException e) { opcion = -1; }

            switch (opcion) {
                case 1 -> mostrarFirmas();
                case 2 -> insertarFirma(reader);
                case 3 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 3);

        reader.close();
    }

    private static void mostrarFirmas() {
        File f = new File(FICHERO);
        if (!f.exists() || f.length() == 0) {
            System.out.println("El libro está vacío.");
            return;
        }
        System.out.println("\n--- Firmas ---");
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            int n = 1;
            while ((linea = br.readLine()) != null) {
                System.out.println(n++ + ". " + linea);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void insertarFirma(Scanner sc) {
        System.out.print("Tu nombre: ");
        String nombre = sc.nextLine().trim();

        File f = new File(FICHERO);
        if (f.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    if (linea.equalsIgnoreCase(nombre)) {
                        System.out.println("Ya existe esa firma.");
                        return;
                    }
                }
            } catch (IOException e) {
                System.out.println("Error al verificar: " + e.getMessage());
                return;
            }
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FICHERO, true))) {
            bw.write(nombre);
            bw.newLine();
            System.out.println("Firma añadida. ¡Gracias!");
        } catch (IOException e) {
            System.out.println("Error al escribir: " + e.getMessage());
        }
    }
}

