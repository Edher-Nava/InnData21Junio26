import java.util.Scanner;

public class Condicionales {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nombre;
        int edad;
        double asistencia, calificacion;
        System.out.print("¿Cuál es tu edad? ");
        edad = input.nextInt();
        input.nextLine();

        if (edad >= 18) {
            System.out.println("Eres mayor de edad.");
        } else {
            System.out.println("Eres menor de edad.");
        }

        System.out.println("¿Cuál es tu nombre? ");
        nombre = input.nextLine();
        System.out.println("¿Cuál es tu porcentaje de asistencia? ");
        asistencia = input.nextDouble();
        System.out.println("¿Cuál es tu calificación de un rango de 0 a 100? ");
        calificacion = input.nextDouble();

        if (asistencia >= 75 && calificacion >= 80) {
            System.out.println("¡Felicidades " + nombre + ", has aprobado el curso!");
        } else {
            System.out.println("Lo siento " + nombre + ", no has aprobado el curso.");
        }
    }
}
