package ejercicioBodega;

public class Articulos {
    // Atributos
    private Integer id;
    private String nombre;
    private Integer codigoDeBarras;
    private Integer precio;
    private String existencia;

    // Constructor
    public Articulos() {
    }

    public Articulos(Integer id, String nombre, Integer codigoDeBarras, Integer precio, String existencia) {
        this.id = id;
        this.nombre = nombre;
        this.codigoDeBarras = codigoDeBarras;
        this.precio = precio;
        this.existencia = existencia;
    }

    // Getters & Setters
    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCodigoDeBarras() {
        return this.codigoDeBarras;
    }

    public void setCodigoDeBarras(Integer codigoDeBarras) {
        this.codigoDeBarras = codigoDeBarras;
    }

    public Integer getPrecio() {
        return this.precio;
    }

    public void setPrecio(Integer precio) {
        this.precio = precio;
    }

    public String getExistencia() {
        return this.existencia;
    }

    public void setExistencia(String existencia) {
        this.existencia = existencia;
    }
}
