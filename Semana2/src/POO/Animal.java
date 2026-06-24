package POO;
/* La clase puede ser normal o abstracta solo para ejemplo de los ejercicios en clase*/
public abstract class Animal {

    // Atributos protected
    protected String nombre;
    protected Integer edad;

    // Método constructor
    public Animal(String nombre, Integer edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Métodos
    //public void emitirSonido() { System.out.println("Estoy emitiendo un sonido"); }

    public void correr() { System.out.println("Estoy corriendo!!!"); }

    // Métodos abstractos
    public abstract void emitirSonido();
    public abstract void comer();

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
