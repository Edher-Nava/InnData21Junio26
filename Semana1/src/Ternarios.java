import java.util.Scanner;

public class Ternarios {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        byte calif;

        System.out.println("¿Cuál es tu calificación? ");
        calif = input.nextByte();

        // El operador ternario se compone de tres partes: la condición, el valor si la condición es verdadera y el valor si la condición es falsa.
        // Y su estructura se compone de la siguiente manera: condición ? valor_si_verdadero : valor_si_falso;
        // El String del principio es el valor que se asignará a la variable respuesta dependiendo de si la condición calif >= 60 es verdadera o falsa.
        String respuesta = (calif >= 60) ? "¡Felicidades, has aprobado el curso!" : "Lo siento, no has aprobado el curso.";

        System.out.println(respuesta);
    }
}
