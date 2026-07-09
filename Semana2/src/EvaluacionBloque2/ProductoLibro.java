package EvaluacionBloque2;

public class ProductoLibro extends ProductoAbstracto{
    // Atributos especificos de ProductoLibro
    private String autor;
    private String editorial;

    // Constructores
    public ProductoLibro() {
    }

    public ProductoLibro(String codigo, String nombre, String descripcion, Double precio, String autor, String editorial) {
        super(codigo, nombre, descripcion, precio);
        this.autor = autor;
        this.editorial = editorial;
    }

    // Getters & Setters
    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    // Implementacion del método motraProducto
    @Override
    public void mostrarProducto() {
        super.mostrarProducto();
        System.out.println("Autor = " + autor);
        System.out.println("Editorial = " + editorial);
    }
}
