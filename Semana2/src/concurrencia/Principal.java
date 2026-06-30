package concurrencia;

public class Principal {
    public static void main(String[] args) {
        // Instancias e impementacion de HilosRunnable
        HilosRunnable tarea1 = new HilosRunnable("Tarea - 1");
        HilosRunnable tarea2 = new HilosRunnable("Tarea - 2");

        Thread hilos1 = new Thread(tarea1);
        Thread hilos2 = new Thread(tarea2);
        hilos1.start();
        hilos2.start();

        // Instancias y herencias de HilosThread
        HilosThread tarea3 = new HilosThread("Tarea - 3");
        HilosThread tarea4 = new HilosThread("Tarea - 4");
        tarea3.start();
        tarea4.start();
        System.out.println("Hilos principalea lanzados");
    }
}
