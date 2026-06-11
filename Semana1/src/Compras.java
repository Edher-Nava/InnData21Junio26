import java.util.Scanner;

public class Compras {
    public static void main(String[] args) {
        Scanner input  = new Scanner(System.in);
        int cantidad;
        double precio, suma = 0;
        System.out.println("Cuántos articulos vas a comprar: ");
        cantidad = input.nextInt();
        for (int i = 1; i <= cantidad; i++) {
            System.out.println("Cuánto cuesta el articulo: " + i + "?");
            // precio += input.nextDouble();
            precio = input.nextDouble();
            suma += precio;
        }
        System.out.println("El total a pagar es: $" + suma);
    }
}
