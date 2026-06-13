import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ColeccionesLista {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombre;

        List<String> alumnos = new ArrayList<>();
        System.out.print("Ingrese el número de alumnos: ");
        int numeroAlumnos = sc.nextInt();
        // Limpiar el buffer después de leer el número
        sc.nextLine();

        for (int i = 0; i < numeroAlumnos; i++) {
            System.out.println("¿Cual es el nombre?");
            nombre = sc.nextLine();
            alumnos.add(nombre);
            //alumnos.add(sc.nextLine()); // Esta línea también funciona, pero es mejor usar una variable para mayor claridad
        }
        System.out.print("Los alumnos ingresados son: " + alumnos + " \n");
        alumnos.add(0, "Juan"); // Agrega "Juan" al inicio de la lista
        System.out.println("Lista después de agregar a Juan al inicio: " + alumnos); // Imprime la lista después de agregar a Juan
        System.out.println("El tercer alumno de la lista es: " + alumnos.get(2)); // Imprime el tercer alumno de la lista

        for (String name : alumnos) {
            System.out.println(name.toUpperCase());
        }
    }
}
