package POO;

public class Jefe extends Gerente{
    // Atributos
    private String desarrollo;

    // Constructor
    public Jefe(String nombre, String genero, Integer edad, String puesto, Integer idColaborador, Integer sueldo, String area, String desarrollo) {
        super(nombre, genero, edad, puesto, idColaborador, sueldo, area);
        this.desarrollo = desarrollo;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("Genero: " + getGenero());
        System.out.println("Edad: " + getEdad());
        System.out.println("Puesto: " + getPuesto());
        System.out.println("idColaborador: " + getIdColaborador());
        System.out.println("sueldo: " + getSueldo());
        System.out.println("area: " + getArea());
        System.out.println("desarrollo: " + getDesarrollo());
    }

    // Getters & Setters
    public String getDesarrollo() {
        return this.desarrollo;
    }

    public void setDesarrollo(String desarrollo) {
        this.desarrollo = desarrollo;
    }
}
