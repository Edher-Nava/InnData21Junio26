package concurrencia;

public class HilosRunnable implements Runnable {
    // Atributos
    private String nombre;

    // Constructores
    public HilosRunnable(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(nombre + ": Contador " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(nombre + " interrumpido.");
            }
        }
        System.out.println(nombre + " termindo.");
    }
}
