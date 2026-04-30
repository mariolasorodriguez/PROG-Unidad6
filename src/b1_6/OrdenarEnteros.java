package b1_6;

import java.io.*;
import java.util.*;

public class OrdenarEnteros {
    public static void main(String[] args) {

        String rutaEntrada = "src/b1_6/numeros_entrada.txt";
        String rutaSalida  = "src/b1_6/numeros_ordenados.txt";

        List<Integer> numeros = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaEntrada))) {

            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (!linea.isEmpty()) {
                    numeros.add(Integer.parseInt(linea));
                }
            }

        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
            return;
        } catch (NumberFormatException e) {
            System.out.println("Formato incorrecto: " + e.getMessage());
            return;
        }

        Collections.sort(numeros);
        System.out.println("Números ordenados: " + numeros);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaSalida))) {

            for (int n : numeros) {
                bw.write(String.valueOf(n));
                bw.newLine();
            }
            System.out.println("Guardados en: " + rutaSalida);

        } catch (IOException e) {
            System.out.println("Error al escribir: " + e.getMessage());
        }
    }
}