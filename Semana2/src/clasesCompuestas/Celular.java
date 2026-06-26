package clasesCompuestas;

public class Celular {
    // Atributos
    private String marca;
    private String modelo;
    private String color;
    private Double precio;
    private String tamanio;
    private Procesador procesador;
    private Memoria memoria;

    // Constructores
    public Celular() {
    }

    public Celular(String marca, String modelo, String color, Double precio, String tamanio, Procesador procesador, Memoria memoria) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.precio = precio;
        this.tamanio = tamanio;
        this.procesador = procesador;
        this.memoria = memoria;
    }

    // Métodos
    public void mostrar() {
        System.out.println("Celular en venta marca: " + this.marca + ", modelo " + this.modelo + ", color " + this.color + ", precio " +
                this.precio + ", tamaño de pantalla " + this.tamanio + ", procesador " + this.procesador.getMarca() +
                " " + this.procesador.getVelocidad() + ", con capacidad de almacenamiento de " +
                this.memoria.getAlmacenamiento() + " y memoria ram de " + this.memoria.getRam());
    }

    // Getters & Setters
    public String getMarca() {
        return this.marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return this.modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return this.color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Double getPrecio() {
        return this.precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getTamanio() {
        return this.tamanio;
    }

    public void setTamanio(String tamanio) {
        this.tamanio = tamanio;
    }

    public Procesador getProcesador() {
        return this.procesador;
    }

    public void setProcesador(Procesador procesador) {
        this.procesador = procesador;
    }

    public Memoria getMemoria() {
        return this.memoria;
    }

    public void setMemoria(Memoria memoria) {
        this.memoria = memoria;
    }
}
