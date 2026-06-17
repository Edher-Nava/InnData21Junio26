import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class ColeccionesColas {
    public static void main(String[] args) {
        //Queue <String> filaTortillas = new LinkedList<>();
        Queue <String> filaTortillas = new PriorityQueue<>();
        filaTortillas.add("Carolina");
        filaTortillas.add("Itzel");
        filaTortillas.add("Gustavo");
        System.out.println(filaTortillas);

        while (!filaTortillas.isEmpty()) {
            System.out.println("Estoy atendiendo a " + filaTortillas.poll());
            //filaTortillas.remove();
        }

        System.out.println(filaTortillas.poll());

        Queue <Integer> id = new PriorityQueue<>();
        id.add(30);
        id.add(3);
        id.add(50);
        System.out.println(id);
    }
}
