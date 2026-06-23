package POO;

public class Trabajador extends Persona{
    // Atributos
    protected String puesto;
    protected Integer idColaborador;
    protected Integer sueldo;

    // Constructor
    public Trabajador(String nombre, String genero, Integer edad, String puesto, Integer idColaborador, Integer sueldo) {
        super(nombre, genero, edad);
        this.puesto = puesto;
        this.idColaborador = idColaborador;
        this.sueldo = sueldo;
    }

    // Getters & Setters
    public String getPuesto() {
        return this.puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public Integer getIdColaborador() {
        return this.idColaborador;
    }

    public void setIdColaborador(Integer idColaborador) {
        this.idColaborador = idColaborador;
    }

    public Integer getSueldo() {
        return this.sueldo;
    }

    public void setSueldo(Integer sueldo) {
        this.sueldo = sueldo;
    }
}
