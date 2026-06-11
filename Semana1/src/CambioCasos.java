import java.util.Scanner;

public class CambioCasos {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        /* El método System.out.println() se utiliza para imprimir un mensaje en la consola.
        En este caso, se utiliza para mostrar un menú de actividades al usuario.
        El menú se muestra utilizando un bloque de texto (""" Bloque de texto """) que se introdujo en Java 15,
        lo que permite escribir texto de varias líneas de manera más legible.
         */
        System.out.println("""
                ***Menú de actividades***
                a) Lecturas
                b) Películas
                c) Museos
                d) Salir
                ¿Cuál es tu opción? 
                """);
        char opcion = input.next().charAt(0);

        /* El switch es una estructura de control que permite ejecutar diferentes bloques de código dependiendo del valor de una variable.
        En este caso, la variable opcion se compara con los casos 'a', 'b', 'c' y 'd'.
        Si el valor de opcion coincide con alguno de estos casos, se ejecutará el bloque de código correspondiente.
        Si no coincide con ninguno de los casos, se ejecutará el bloque de código del default,
        que en este caso muestra un mensaje indicando que la opción no es válida.
         */
        switch (opcion) {
            case 'a', 'A' -> System.out.println("Has seleccionado la opción de Lecturas.");
            case 'b', 'B' -> System.out.println("Has seleccionado la opción de Películas.");
            case 'c', 'C' -> System.out.println("Has seleccionado la opción de Museos.");
            case 'd', 'D' -> System.out.println("Has seleccionado la opción de Salir. ¡Hasta luego!");
            default -> System.out.println("Opción no válida. Por favor, selecciona una opción del menú.");
        }
    }
}
