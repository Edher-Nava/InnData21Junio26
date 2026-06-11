public class Variables {
    public static void main(String[] args) {
        int x = 5, z = 10, y = -6;

        System.out.println("Valor de x: " + x + ", Valor de z: " + z + ", Valor de y: " + y);
        x = z + y;
        System.out.println("Valor de x: " + x + ", Valor de z: " + z + ", Valor de y: " + y);
        x = x + y;
        System.out.println("Valor de x: " + x + ", Valor de z: " + z + ", Valor de y: " + y);
        y = y + z + x;
        System.out.println("Valor de x: " + x + ", Valor de z: " + z + ", Valor de y: " + y);
        z = x + 5 + y + x;
        System.out.println("Valor de x: " + x + ", Valor de z: " + z + ", Valor de y: " + y);
    }
}
