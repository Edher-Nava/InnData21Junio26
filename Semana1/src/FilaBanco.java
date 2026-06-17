/*
* Programa que simula la fila de un banco donde atienda a los primeros que van llegando, metodología FiFo
*/

import java.util.LinkedList;
import java.util.Queue;

public class FilaBanco {
    public static void main(String[] args) {
        Queue<String> filaBanco = new LinkedList<>();
        filaBanco.add("Ana");
        filaBanco.add("Edher");
        filaBanco.add("Carlos");
        System.out.println("La fila del banco consta de : " + filaBanco);

        while (!filaBanco.isEmpty()) {
            System.out.println("Actualmente estoy atendiendo a : " + filaBanco.poll());
        }

        if (filaBanco.isEmpty()) {
            System.out.println("Actualmente la fila consta de " + filaBanco);
        }
    }
}
