import java.util.Scanner;

public class ExcepcionesTryCatch {
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(System.in);

            System.out.println("Ingresa un numero: ");
            int numero = input.nextInt();
        } catch (Exception e) {
            System.out.println("Ingresa solo numeros.");
        } finally {
            System.out.println("Fin del prgrama." +
                    "Hasta luego!!!");
        }
    }
}
