package concurrencia;

public class HilosThread extends Thread{
    // Atributos
    private String nombre;

    // Constructores
    public HilosThread(String nombre) {
        super(nombre);
        this.nombre = nombre;
    }

    @Override
    public void run () {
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
