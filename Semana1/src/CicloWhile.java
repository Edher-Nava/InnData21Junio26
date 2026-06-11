import java.util.Scanner;

public class CicloWhile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Cuanto dinero tienes para comprar articulos? ");
        double dinero = sc.nextDouble();

        /*El ciclo while se ejecutará mientras la condición sea verdadera.
        En este caso, el ciclo continuará ejecutándose mientras el dinero sea mayor que 0.
        Dentro del ciclo, se le pedirá al usuario que ingrese el costo del artículo que desea comprar.
        Si el costo es mayor que el dinero disponible, se mostrará un mensaje indicando que no tiene suficiente dinero para comprar ese artículo.
        Si el costo es menor o igual al dinero disponible, se restará el costo del dinero y se mostrará un mensaje confirmando la compra
        y el dinero restante.
         */
        while (dinero > 0) {
            System.out.println("¿Cuánto cuesta el articulo que quieres comprar? ");
            double costo = sc.nextDouble();
            if (costo > dinero) {
                System.out.println("No tienes suficiente dinero para comprar este articulo.");
            } else {
                dinero -= costo;
                System.out.println("Has comprado el articulo por $" + costo);
                System.out.println("Dinero restante: $" + dinero);
            }
        }
    }
}
