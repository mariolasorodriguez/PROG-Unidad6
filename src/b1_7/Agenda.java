package b1_7;

import java.io.*;
import java.util.*;

public class Agenda {

    private static final int MAX_CONTACTOS = 20;
    private static final String FICHERO = "src/b1_7/agenda.txt";

    private static TreeMap<String, String> agenda = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    public static void main(String[] args) {
        cargarAgenda();
        Scanner reader = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== AGENDA =====");
            System.out.println("1. Nuevo contacto");
            System.out.println("2. Buscar por nombre");
            System.out.println("3. Mostrar todos");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            opcion = leerInt(reader);

            switch (opcion) {
                case 1 -> nuevoContacto(reader);
                case 2 -> buscarContacto(reader);
                case 3 -> mostrarTodos();
                case 4 -> guardarAgenda();
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 4);

        reader.close();
    }

    private static void nuevoContacto(Scanner sc) {
        if (agenda.size() >= MAX_CONTACTOS) {
            System.out.println("Agenda llena (máximo " + MAX_CONTACTOS + " contactos).");
            return;
        }
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();
        if (agenda.containsKey(nombre)) {
            System.out.println("El contacto ya existe.");
            return;
        }
        System.out.print("Teléfono: ");
        String telefono = sc.nextLine().trim();
        agenda.put(nombre, telefono);
        System.out.println("Contacto añadido.");
    }

    private static void buscarContacto(Scanner sc) {
        System.out.print("Nombre a buscar: ");
        String nombre = sc.nextLine().trim();
        String tel = agenda.get(nombre);
        if (tel != null) {
            System.out.println("Teléfono: " + tel);
        } else {
            System.out.println("Contacto no encontrado.");
        }
    }

    private static void mostrarTodos() {
        if (agenda.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }
        System.out.println("\n--- Contactos (orden alfabético) ---");
        agenda.forEach((n, t) ->
                System.out.println("  " + n + " - " + t));
    }

    private static void guardarAgenda() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FICHERO))) {
            for (Map.Entry<String, String> e : agenda.entrySet()) {
                bw.write(e.getKey() + ";" + e.getValue());
                bw.newLine();
            }
            System.out.println("Agenda guardada. ¡Hasta pronto!");
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    private static void cargarAgenda() {
        File f = new File(FICHERO);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";", 2);
                if (partes.length == 2) {
                    agenda.put(partes[0], partes[1]);
                }
            }
            System.out.println("Agenda cargada (" + agenda.size() + " contactos).");
        } catch (IOException e) {
            System.out.println("No se pudo cargar la agenda: " + e.getMessage());
        }
    }

    private static int leerInt(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}