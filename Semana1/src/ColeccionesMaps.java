import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class ColeccionesMaps {
    public static void main(String[] args) {

        // El HashMap no tiene un oreden con las llaves
        // Map <String, Double> listaCalificaciones = new HashMap<>();
        // El TreeMap sigue un orden basado en el código ASCII
        Map <String, Double> listaCalificaciones = new TreeMap<>();
        // El LinkedHashMap sigue el orden que uno le ponga o declare las llaves
        // Map <String, Double> listaCalificaciones = new LinkedHashMap<>();

        listaCalificaciones.put("Andrea", 9.5);
        listaCalificaciones.put("Jimena", 8.3);
        listaCalificaciones.put("Pancha", 7.5);
        listaCalificaciones.put("Raúl", 9.5);
        System.out.println(listaCalificaciones);
        System.out.println(listaCalificaciones.keySet());

        for (String nombre : listaCalificaciones.keySet()) {
            System.out.println("La calificacion de " + nombre + " es " + listaCalificaciones.get(nombre));
        }

        // El replace solo cambia la clave, mas no el valor
        listaCalificaciones.replace("Angelica", 5.6);
        System.out.println(listaCalificaciones);

    }
}
