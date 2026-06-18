import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FuncionLambdaStream {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List <String> personas = new ArrayList<>();
        personas.add("Guadalupe");
        personas.add("Oscar");
        personas.add("Genaro");
        personas.add("Augusto");
        System.out.println(personas);

        // Filtar nombres que empiecen con G mayúscula
        // Streams
        System.out.println("Ingresa la letra por la cual deseas filtrar la busqueda de nombres: ");
        String opcion = input.nextLine();
        List <String> personasConG = personas.stream().filter(nombres->nombres.contains(opcion)).toList();
        System.out.println(personasConG);
        System.out.println(personas.stream().map(n->n.toUpperCase()).toList());
        // System.out.println(personas.stream().map(String::toUpperCase).toList()); // Lambda remplazado con metodo referenciado
        // Lista ordenada
        System.out.println(personas.stream().sorted().toList());
    }
}
