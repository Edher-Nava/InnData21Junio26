package EvaluacionBloque2;

import java.util.ArrayList;
import java.util.List;

public class Libreria {
    // Atributos
    private String nombre;
    private List<Categoria> categorias;

    // Constructores
    public Libreria() {
    }

    public Libreria(String nombre, List<Categoria> categorias) {
        this.nombre = nombre;
        this.categorias = categorias;
    }

    // Getters & Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Categoria> getCategorias() {
        return categorias;
    }

    public void setCategorias(List<Categoria> categorias) {
        this.categorias = categorias;
    }

    // Métodos
    // Agregar categoria a la libreria
    public void agregarCategoria(Categoria categoria) {
        if (this.categorias == null) {
            this.categorias = new ArrayList<>();
        }
        this.categorias.add(categoria);
    }

    // LIsta de categorias
    public void mostrarCategorias() {
        System.out.println("Librería: " + nombre);
        System.out.println("Total de categorías: " + (categorias != null ? categorias.size() : 0));
        if (categorias != null) {
            for (Categoria c : categorias) {
                c.mostrarProductos();
                System.out.println("*********************");
            }
        }
    }
}
