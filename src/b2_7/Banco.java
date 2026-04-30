package b2_7;

import java.io.*;
import java.util.*;

public class Banco {

    public static void main(String[] args) {
        String archivo = "src/b2_7/clientes.txt";
        ArrayList<String> clientes = new ArrayList<>();

        File f = new File(archivo);
        if (f.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    if (!linea.trim().isEmpty()) clientes.add(linea.trim());
                }
                System.out.println("Clientes cargados: " + clientes.size());
            } catch (IOException e) {
                System.out.println("Error al cargar: " + e.getMessage());
            }
        }

        Scanner reader = new Scanner(System.in);
        int opcion = 0;
        do {
            System.out.println("\n=== BANCO ===");
            System.out.println("1. Alta cliente");
            System.out.println("2. Baja cliente");
            System.out.println("3. Listar clientes");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            opcion = Integer.parseInt(reader.nextLine().trim());

            if (opcion == 1) {
                System.out.print("DNI: ");
                String dni = reader.nextLine().trim().toUpperCase();
                boolean existe = false;
                for (String c : clientes) {
                    if (c.split(";")[0].equals(dni)) { existe = true; break; }
                }
                if (existe) {
                    System.out.println("Ya existe ese DNI.");
                } else {
                    System.out.print("Nombre completo: ");
                    String nombre = reader.nextLine().trim();
                    System.out.print("Fecha nacimiento (dd/MM/yyyy): ");
                    String fecha = reader.nextLine().trim();
                    System.out.print("Saldo: ");
                    String saldo = reader.nextLine().trim();
                    clientes.add(dni + ";" + nombre + ";" + fecha + ";" + saldo);
                    Collections.sort(clientes);
                    System.out.println("Cliente añadido.");
                }

            } else if (opcion == 2) {
                System.out.print("DNI a eliminar: ");
                String dni = reader.nextLine().trim().toUpperCase();
                boolean eliminado = false;
                for (int i = 0; i < clientes.size(); i++) {
                    if (clientes.get(i).split(";")[0].equals(dni)) {
                        clientes.remove(i);
                        eliminado = true;
                        break;
                    }
                }
                System.out.println(eliminado ? "Cliente eliminado." : "DNI no encontrado.");

            } else if (opcion == 3) {
                if (clientes.isEmpty()) {
                    System.out.println("No hay clientes registrados.");
                } else {
                    double maxSaldo  = Double.MIN_VALUE;
                    double minSaldo  = Double.MAX_VALUE;
                    double sumaSaldo = 0;
                    for (String c : clientes) {
                        String[] p = c.split(";");
                        System.out.println(p[0] + " - " + p[1] + " - Saldo: " + p[3]);
                        double saldo = Double.parseDouble(p[3]);
                        sumaSaldo += saldo;
                        if (saldo > maxSaldo) maxSaldo = saldo;
                        if (saldo < minSaldo) minSaldo = saldo;
                    }
                    System.out.println("Saldo máximo: "  + maxSaldo);
                    System.out.println("Saldo mínimo: "  + minSaldo);
                    System.out.println("Saldo promedio: " + (sumaSaldo / clientes.size()));
                }
            }

        } while (opcion != 4);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (String c : clientes) {
                bw.write(c);
                bw.newLine();
            }
            System.out.println("Datos guardados. ¡Hasta pronto!");
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
        reader.close();
    }
}