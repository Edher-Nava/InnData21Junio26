import java.util.Scanner;

public class CicloDoWhile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Cuanto dinero tienes para comprar articulos? ");
        double dinero = sc.nextDouble();

        do {
            System.out.println("¿Cuánto cuesta el articulo que quieres comprar? ");
            double costo = sc.nextDouble();
            if (costo > dinero) {
                System.out.println("No tienes suficiente dinero para comprar este articulo.");
            } else {
                dinero -= costo;
                System.out.println("Has comprado el articulo por $" + costo);
                System.out.println("Dinero restante: $" + dinero);
            }
        } while (dinero > 0);
    }
}
