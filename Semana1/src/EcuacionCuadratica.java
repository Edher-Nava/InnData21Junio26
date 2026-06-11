import java.util.Scanner;
/*
 * Programa que solicita al usuario ingresar los coeficientes de una ecuación cuadrática (a, b, c)
 * y luego calcule e imprima las soluciones de la ecuación utilizando la fórmula cuadrática.
 */

public class EcuacionCuadratica {
    public static void main(String[] args) {

        double a, b, c, x, x2, discriminante;

        Scanner input = new Scanner(System.in);
        System.out.print("Ingrese el coeficiente a: ");
        a = input.nextDouble();
        System.out.print("Ingrese el coeficiente b: ");
        b = input.nextDouble();
        System.out.print("Ingrese el coeficiente c: ");
        c = input.nextDouble();

        discriminante = b * b - 4 * a * c;
        x = (-b + discriminante) / (2 * a);
        x2 = (-b - discriminante) / (2 * a);

        System.out.println("Las soluciones de la ecuación cuadrática son x1 = " + x + " y x2 = " + x2);
    }
}
