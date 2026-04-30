package b1_8;

import java.io.*;
import java.util.*;

public class Temperaturas {

    private static final String FICHERO = "src/b1_8/temperaturas.txt";
    private static final String CABECERA = "Fecha,Temperatura maxima,Temperatura minima";

    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MeteoTiempo ===");
            System.out.println("1. Registrar nueva temperatura");
            System.out.println("2. Mostrar historial de registros");
            System.out.println("3. Salir");
            System.out.print("Opción: ");
            opcion = leerInt(reader);

            switch (opcion) {
                case 1 -> registrarTemperatura(reader);
                case 2 -> mostrarHistorial();
                case 3 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 3);

        reader.close();
    }

    private static void registrarTemperatura(Scanner sc) {
        System.out.print("Fecha (AAAA-MM-DD): ");
        String fecha = sc.nextLine().trim();
        System.out.print("Temperatura máxima: ");
        String tMax = sc.nextLine().trim();
        System.out.print("Temperatura mínima: ");
        String tMin = sc.nextLine().trim();

        boolean ficheroExiste = new File(FICHERO).exists();

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(FICHERO, true))) {

            if (!ficheroExiste) {
                bw.write(CABECERA);
                bw.newLine();
            }
            bw.write(fecha + "," + tMax + "," + tMin);
            bw.newLine();
            System.out.println("Registro guardado.");

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    private static void mostrarHistorial() {
        File f = new File(FICHERO);
        if (!f.exists()) {
            System.out.println("No hay datos registrados aún.");
            return;
        }

        double globalMax = Double.MIN_VALUE;
        double globalMin = Double.MAX_VALUE;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea = br.readLine();

            System.out.println("\nFecha          | T.Máx | T.Mín");

            while ((linea = br.readLine()) != null) {
                String[] p = linea.split(",");
                if (p.length < 3) continue;

                double tMax = Double.parseDouble(p[1]);
                double tMin = Double.parseDouble(p[2]);

                System.out.println(p[0] + " | " + tMax + " | " + tMin);

                if (tMax > globalMax) globalMax = tMax;
                if (tMin < globalMin) globalMin = tMin;
            }

            System.out.println("T. máxima registrada: " + globalMax);
            System.out.println("T. mínima registrada: " + globalMin);

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al leer el historial: " + e.getMessage());
        }
    }

    private static int leerInt(Scanner sc) {
        try { return Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { return -1; }
    }
}