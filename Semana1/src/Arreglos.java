import java.util.Scanner;

public class Arreglos {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        /*System.out.println("¿Cuántos alumnos va a ingresa? ");
        int cantAlumnos = sc.nextInt(); // Se comenta este bloque para no pedir la cantidad de alumnos,
        porque el Scanner se queda en el buffer y no permite ingresar los nombres,
        se puede solucionar con un sc.nextLine() después del sc.nextInt() para limpiar el buffer,
        pero en este caso se opta por no pedir la cantidad de alumnos y simplemente crear un arreglo de 3 elementos. */

        String nommbres [] = new String[3];

        for (int i = 0; i < nommbres.length; i++) {
            System.out.println("Ingrese el nombre del alumno ");
            nommbres[i] = sc.nextLine();
        }

        System.out.print("Los nombres de los alumnos son : ");
        for (String pasoLista : nommbres) {
            System.out.print(pasoLista + " ");
        }
    }
}
