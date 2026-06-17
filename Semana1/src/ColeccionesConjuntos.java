import java.util.HashSet;

public class ColeccionesConjuntos {
    public static void main(String[] args) {
        HashSet <String> nombres = new HashSet<>();
        nombres.add("Esmeralda");
        nombres.add("Diego");
        nombres.add("Arturo");
        System.out.println(nombres);
        System.out.println("El tamaño del conjunto nombres es = " + nombres.size());
        nombres.clear();
        System.out.println(nombres);
        nombres.add("Gustavo");
        for (String n : nombres) {
            System.out.println(n);
        }
    }
}
