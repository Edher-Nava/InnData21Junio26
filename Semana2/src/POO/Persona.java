package POO;

import org.w3c.dom.ls.LSOutput;

public class Persona {
    // Atributos
    protected String nombre;
    protected String genero;
    protected Integer edad;

    // Constructor
    public Persona(String nombre, String genero, Integer edad) {
        this.nombre = nombre;
        this.genero = genero;
        this.edad = edad;
    }

    // Getters & Setters
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return this.genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getEdad() {
        return this.edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }
}
