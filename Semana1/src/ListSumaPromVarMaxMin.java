import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/* Programa que permita al usuario inresar una serie de numeros enteros.
calcular la suma, el promedio, el valor maximo y el valor minimo */

public class ListSumaPromVarMaxMin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numeros = 0, cantidadNumeros, sumatoria = 0, numMax = 0;
        double promedio = 0.0;
        List<Integer> listaNumeros = new ArrayList<>();

        // Se ingresa la cantidad de numeros a trabajar, que en otras palabras es el tamaño de la lista listaNumeros
        System.out.println("""
                ***Programa que calcula la suma, el promedio, el valor máximo y el valor mínimo de una cierta cantidad de numeros ingresados***
                Ingresa la cantidad de numeros: """);
        cantidadNumeros = sc.nextInt();
        sc.nextLine();

        // Se llena la lista listaNumeros y se calcula la sumatorio y el promedio
        for (int i = 0; i < cantidadNumeros; i++) {
            System.out.println("¿Cuál es el numero?");
            numeros = sc.nextInt();
            listaNumeros.add(numeros);
            sumatoria += numeros; // Sumatoria
            promedio = (double) sumatoria/cantidadNumeros;// Promedio
        }

        // Impresión de la lista, la sumatoria y el promedio
        System.out.println("Lista de los numero inresados: " + listaNumeros + " "); // Lista
        System.out.println("Sumatoria: " + sumatoria);// Sumatoria
        System.out.println("Promedio: " + promedio); // Promedio

        // Encuentra el valor máximo de la lista
        for (int buscarNum : listaNumeros) {
            if (buscarNum > numMax) {
                numMax = buscarNum;
            }
        }
        System.out.println("El valor máximo de los numeros ingresados es: " + numMax); // Imprime el valor máximo encontrado

        // Encuentra el valor mínimo de la lista
        int numMin = numMax;
        for (int buscarNum : listaNumeros) {
            if (buscarNum < numMin) {
                numMin = buscarNum;
            }
        }
        System.out.println("El valor mínimo de los numeros ingresados es: " + numMin); // Imprime el valor mínimo encontrado
    }
}
