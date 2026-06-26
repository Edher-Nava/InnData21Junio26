package clasesCompuestas;

public class Procesador {
    // Atributos
    private String marca;
    private String velocidad;

    // Constructores
    public Procesador() {
    }

    public Procesador(String marca, String velocidad) {
        this.marca = marca;
        this.velocidad = velocidad;
    }

    // Getter & Setters
    public String getMarca() {
        return this.marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getVelocidad() {
        return this.velocidad;
    }

    public void setVelocidad(String velocidad) {
        this.velocidad = velocidad;
    }
}
