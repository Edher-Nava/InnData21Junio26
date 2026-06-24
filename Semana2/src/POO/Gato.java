package POO;

public class Gato extends Animal{

    // Atributos
    private String color;
    private String genero;
    private String raza;

    // Método constructor, para inicializar los atributos de la clase
    public Gato(String nombre, String color, String genero, String raza, Integer edad) {
        super(nombre, edad);
        this.color = color;
        this.genero = genero;
        this.raza = raza;
    }

    // Métodos
    // Método sobre escrito
    @Override
    public void emitirSonido() {
        System.out.println("¡¡¡Miau!!!");
    }

    @Override
    public void correr() { System.out.println("Estoy escapando!!!"); }

    public void trepar() {
        System.out.println("Estoy trepando");
    }

    public void comer() {
        System.out.println("Estoy comiendo croquetas");
    }

    // Getters & Setters
    // Getters son aquellos con los que obtenemos el valor guardad en el atributo
    public String getColor() {
        return this.color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getGenero() {
        return this.genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getRaza() {
        return this.raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }
}
