package clasesCompuestas;

public class Memoria {
    // Atributos
    private String almacenamiento;
    private String ram;

    // Constructores
    public Memoria() {
    }

    public Memoria(String almacenamiento, String ram) {
        this.almacenamiento = almacenamiento;
        this.ram = ram;
    }

    // Getters & Setters
    public String getAlmacenamiento() {
        return this.almacenamiento;
    }

    public void setAlmacenamiento(String almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public String getRam() {
        return this.ram;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }
}
