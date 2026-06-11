import java.util.Scanner;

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
