import java.util.Scanner;

/*
 * Programa que solicita al usuario ingresar un número entero y determine si es par o impar.
 * El programa se repetirá hasta que el usuario ingrese el número cero '0' para salir.
 */

public class ParImpar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero;

        do {
            System.out.println("""
                Programa para determinar si un número es par o impar.
                Presiona Cero '0' para salir.
                Ingresa un número entero: """);
            numero = sc.nextInt();

            String resultado = (numero % 2 == 0) ? "par" : "impar";
            System.out.println("El número " + numero + " es " + resultado + ".");

            /*if (numero % 2 == 0) {
                System.out.println("El número " + numero + " es par.");
            } else {
                System.out.println("El número " + numero + " es impar.");
            }*/
        } while (numero != 0);
    }
}
