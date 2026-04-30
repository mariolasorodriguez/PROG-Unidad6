package b2_4;

import java.io.*;
import java.util.Scanner;

public class Encriptador {

    private static final String ALFABETO = "abcdefghijklmnopqrstuvwxyz";

    public static void main(String[] args) {

        String rutaCodec   = "src/b2_4/codec.txt";
        String rutaEntrada = "src/b2_4/texto_original.txt";
        String rutaSalida  = "src/b2_4/texto_cifrado.txt";

        String cifrado = cargarCifrado(rutaCodec);
        if (cifrado == null) return;

        try (BufferedReader br = new BufferedReader(new FileReader(rutaEntrada));
             BufferedWriter bw = new BufferedWriter(new FileWriter(rutaSalida))) {

            String linea;
            while ((linea = br.readLine()) != null) {
                bw.write(cifrarLinea(linea, cifrado));
                bw.newLine();
            }
            System.out.println("Fichero cifrado guardado en: " + rutaSalida);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String cargarCifrado(String rutaCodec) {
        try (Scanner sc = new Scanner(new FileReader(rutaCodec))) {
            if (sc.hasNextLine()) {
                return sc.nextLine().trim();
            }
        } catch (IOException e) {
            System.out.println("Error al leer codec.txt: " + e.getMessage());
        }
        return null;
    }

    private static String cifrarLinea(String linea, String cifrado) {
        StringBuilder sb = new StringBuilder();
        for (char c : linea.toCharArray()) {
            int idx = ALFABETO.indexOf(Character.toLowerCase(c));
            if (idx >= 0) {
                char enc = cifrado.charAt(idx);
                sb.append(Character.isUpperCase(c) ? Character.toUpperCase(enc) : enc);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}