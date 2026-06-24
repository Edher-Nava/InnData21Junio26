import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/* Evaluacion del bloque 1 del curso Java 21 InnData
* Este programa debe hacer una lista de n numeros
* Los valores de la lista tienen que ser filtrados por numero mayores a 10
* El resultado de ser multiplicado por 2
* Al ultimo sumado
* Autor: Edher Nava
* Instituto: InnData
* */

public class Evaluacion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        short cantidadNumeros;

        // Mensaje de bienvenida
        System.out.println("***Programa de evaluacion del Bloque 1, Curso Java 21 InnData***");

        // Ciclo en el cual simpre será verdadero para que el programa este corriendo
        // hasta que el usuario indique su termino
        while (true) {
            // Declaracion de lista numeros dentro del ciclo para que en cada corrida nueva
            // la lista se incialice y llene con valores nuevos
            List<Float> numeros = new ArrayList<>();

            try {
                System.out.print("¿Cuántos numeros deseas ingresar? ");
                cantidadNumeros = input.nextShort();
                // Condicion para validar si la opcion ingresada es menor o igual a cero y
                // que de ser verdadera arrojará una excepcion
                if (cantidadNumeros <= 0) {
                    throw new IllegalArgumentException("Ingresa un numero mayor a cero.");
                }

                // Llenado de la lista numeros
                System.out.println("Ahora ingrese los numeros:");
                for (int i = 1; i <= cantidadNumeros; i++) {
                    numeros.add(input.nextFloat());
                }

                List<Float> filtrados = numeros.stream().filter(n -> n > 10).toList(); // Filtro de numero mayores que 10
                System.out.println("Los numero mayores que 10 son: " + filtrados); // Impresión de los numeros filtrados

                List<Float> multiplicados = filtrados.stream().map(n -> n * 2).toList(); // Multipicacion por dos de los numeros filtrados
                System.out.println("Los numero filtrados fueron multiplicados por 2: " + multiplicados); // Impresion de los numeros multiplicados

                double sumatoria = multiplicados.stream().mapToDouble(n -> n).sum(); // Sumatoria de los numero filtrados y multiplicados
                System.out.println("Sumatoria de los numeros filtrados y multiplicados: " + sumatoria); // Impresion de la sumatoria
                input.nextLine(); // Se limpia el buffer del Scanner

            } catch (InputMismatchException e) {
                // Se atrapa la excepcion en caso de ser letras o alguna otra entrada
                System.out.println("Ingresa solo numeros.");
                input.nextLine(); // Se limpia el buffer del Scanner
                continue; // Continua con el ciclo sin preguntar la ejecución de otra simulación
            } catch (IllegalArgumentException e) {
                // Se atrapa la excepcion en caso de ser un numero menor a cero
                System.out.println(e.getMessage());
                input.nextLine(); // Se limpia el buffer del Scanner
                continue; // Continua con el ciclo sin preguntar la ejecución de otra simulación
            }
            // Si el try termina exitosamente, pregunta si desea hacer otra simulacion o salir del programa
            System.out.println("¿Deseas ejecutar otra simulación? (S/N): ");
            String respuesta = input.next().toUpperCase();

            // Condición para validar si la respuesta es negativa o afirmativa
            if (respuesta.equals("N")) {
                System.out.println("Saliendo del programa.\n¡Hasta luego!"); // Mensaje de despedida
                break; // Rompe el ciclo para salir del programa
            }
            System.out.println("***Programa de evaluacion del Bloque 1, Curso Java 21 InnData***"); // Mensaje de bienvenida si el usuario escoge hacer otra simulación
        }
    }
}
