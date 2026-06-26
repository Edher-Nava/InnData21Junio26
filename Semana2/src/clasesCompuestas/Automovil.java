package clasesCompuestas;

public class Automovil {
    // Atributos
    private String color;
    private String marca;
    private String modelo;
    private Motor motor;

    // Constructores
    public Automovil() {
    }

    public Automovil(String color, String marca, String modelo, Motor motor) {
        this.color = color;
        this.marca = marca;
        this.modelo = modelo;
        this.motor = motor;
    }

    // Métodos
    public void mostrar() {
        System.out.println("Mostrando auto de color: " + this.color + ", marca: " + this.marca + ", potencia del motor: " + this.motor.getPotencia());
    }

    // Getters y Setters
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        color = color;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Motor getMotor() {
        return motor;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }
}
