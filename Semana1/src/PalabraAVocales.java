import java.util.Scanner;
/*
 * Programa que solicita al usuario ingresar una palabra y luego imprima todas las vocales presentes en esa palabra.
 */

public class PalabraAVocales {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese una palabra: ");
        String palabra = scanner.nextLine().toLowerCase();

        String arr [] = new String[palabra.length()];
        System.out.println("Las vocales encontradas son: ");
        for (int i = 0; i < palabra.length(); i++) {
            arr[i] = String.valueOf(palabra.charAt(i));

            if (arr[i].equalsIgnoreCase("a") || arr[i].equalsIgnoreCase("e") || arr[i].equalsIgnoreCase("i") || arr[i].equalsIgnoreCase("o") || arr[i].equalsIgnoreCase("u")) {
                System.out.println(arr[i]);
            }
        }
    }
}
