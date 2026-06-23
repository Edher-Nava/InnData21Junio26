package POO;

public class Animal {

    // Atributos protected
    protected String nombre;
    protected Integer edad;

    // Método constructor
    public Animal(String nombre, Integer edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Métodos
    public void emitirSonido() {
        System.out.println("Estoy emitiendo un sonido");
    }

    // Getter & Setter
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getEdad() {
        return this.edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }
}
