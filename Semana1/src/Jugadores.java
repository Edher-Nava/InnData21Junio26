import java.util.HashSet;

public class Jugadores {
    public static void main(String[] args) {
        HashSet <String> jugadores = new HashSet<>();
        jugadores.add("Dani Olmo");
        jugadores.add("Lamine Yamal");
        jugadores.add("Rapinha");
        jugadores.add("Ansu Fati");
        jugadores.add("Neymar");

        for (String n : jugadores) {
            System.out.println(n);
        }

        if (jugadores.contains("Neymar JR")) {
            System.out.println("El jugador Neymar JR se encuentra en la lista.");
        } else {
            System.out.println("El jugador Neymar JR no se encuentra en la lista.");
        }
    }
}
