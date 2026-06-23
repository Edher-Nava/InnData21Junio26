package POO;

public class Gerente extends Trabajador{
    // Atributos
    protected String area;

    // Constructor
    public Gerente(String nombre, String genero, Integer edad, String puesto, Integer idColaborador, Integer sueldo, String area) {
        super(nombre, genero, edad, puesto, idColaborador, sueldo);
        this.area = area;
    }

    // Getters & Setters
    public String getArea() {
        return this.area;
    }

    public void setArea(String area) {
        this.area = area;
    }
}
