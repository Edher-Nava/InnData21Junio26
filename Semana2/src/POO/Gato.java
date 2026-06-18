package POO;

public class Gato {

    // Atributos
    private String color;
    private String genero;
    private String raza;
    private Integer edad;

    // Método constructor, para inicializar los atributos de la clase
    public Gato(String color, String genero, String raza, Integer edad) {
        this.color = color;
        this.genero = genero;
        this.raza = raza;
        this.edad = edad;
    }

    // Métodos
    public void maullar() {
        System.out.println("¡¡¡Miau!!!");
    }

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

    public Integer getEdad() {
        return this.edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }
}
