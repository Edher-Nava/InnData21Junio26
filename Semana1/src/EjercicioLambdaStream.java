import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EjercicioLambdaStream {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List <String> personas = new ArrayList<>();
        personas.add("Edher");
        personas.add("Pablo");
        personas.add("Armando");
        personas.add("Elisa");
        personas.add("Keren");
        System.out.println(personas);

        System.out.println(personas.stream().sorted().map(n->n.toUpperCase()).toList());

        System.out.println("Ingresa la letra por la cual deseas filtrar la busqueda de nombres: ");
        String opcion = input.nextLine().toUpperCase();
        List <String> filtroPersonas = personas.stream().filter(nombres->nombres.contains(opcion)).sorted().toList();
        System.out.println(filtroPersonas);
    }
}
