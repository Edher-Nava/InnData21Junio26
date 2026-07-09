package EvaluacionBloque2;

import java.util.ArrayList;
import java.util.List;

public class Categoria {
    // Atribustos
    private String nombre;
    private List<Producto> productos = new ArrayList<>();

    // Constructores
    public Categoria(String nombre, List<Producto> productos) {
        this.nombre = nombre;
        this.productos = productos;
    }

    public Categoria() {
    }

    // Getters & Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    // Métodos
    // Agregar producto a la categoría
    public void agregarProducto(Producto producto) {
        this.productos.add(producto);
    }

    // Lista de productos
    public void mostrarProductos() {
        System.out.println("Categoría: " + nombre);
        System.out.println("Total de productos: " + productos.size());
        System.out.println("Detalles del producto:");
        for (Producto p : productos) {
            p.mostrarProducto();
            System.out.println("*********************");
        }
    }
}
