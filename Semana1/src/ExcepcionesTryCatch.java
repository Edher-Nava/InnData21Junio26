import java.util.InputMismatchException;
import java.util.Scanner;

public class ExcepcionesTryCatch {
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(System.in);

            System.out.println("Ingresa un numero: ");
            int numero = input.nextInt();

            System.out.println("Cuál es tu edad: ");
            int edad = input.nextInt();

            if (edad >= 0 && edad <= 120) {
                if (edad >= 18) {
                    System.out.println("Eres mayor de edad");
                } else System.out.println("Eres menor de edad");
            } else {
                throw new RuntimeException("No es una edad validad");
            }

        } catch (InputMismatchException ex) {
            System.out.println("Ingresa solo numeros.");
        } catch (Exception e) {
            System.out.println("Error " + e);
        } finally {
            System.out.println("Fin del prgrama." +
                    "Hasta luego!!!");
        }
    }
}