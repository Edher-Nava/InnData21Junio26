package POO;

public class Perro extends Animal {

    // Atributos
    private String color;
    private String genero;
    private String raza;

    // Constructor
    public Perro(String nombre, Integer edad, String color, String genero, String raza) {
        super(nombre, edad);
        this.color = color;
        this.genero = genero;
        this.raza = raza;
    }

    // Métodos
    // método sobre escrito
    @Override
    public void emitirSonido () {
        System.out.println("Wau, wau!!!");
    }

    public void morder () {
        System.out.println("Fuiste mordido.");
    }

    // Getters & Setters
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }
}
