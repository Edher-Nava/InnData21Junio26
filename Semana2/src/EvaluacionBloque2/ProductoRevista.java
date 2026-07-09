package EvaluacionBloque2;

public class ProductoRevista extends ProductoAbstracto{
    // Atributos especificos de ProductoRevista
    private String periodicidad;
    private String fechaPublicacion;

    // Constructores
    public ProductoRevista() {
    }

    public ProductoRevista(String codigo, String nombre, String descripcion, Double precio, String periodicidad, String fechaPublicacion) {
        super(codigo, nombre, descripcion, precio);
        this.periodicidad = periodicidad;
        this.fechaPublicacion = fechaPublicacion;
    }

    // Getters & Setters
    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        this.periodicidad = periodicidad;
    }

    public String getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(String fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    // Implementacion del método mostrarProducto
    @Override
    public void mostrarProducto() {
        super.mostrarProducto();
        System.out.println("Periodicidad: " + periodicidad);
        System.out.println("Fecha de Publicación: " + fechaPublicacion);
    }
}
