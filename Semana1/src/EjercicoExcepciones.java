import java.util.Scanner;

public class EjercicoExcepciones {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String palabra = "";

        try {
            System.out.println("Ingresa una oracion, pero no ingreses el caracter #");
            palabra = input.nextLine();

            if (palabra.contains("#")) {
                throw new IllegalArgumentException("Recuerda que la entrada no debe contener el caracter #");
            }
            System.out.println("Entrada valida = " + palabra);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            input.close();
            System.out.println("Hasta luego!!!");
        }
    }
}
