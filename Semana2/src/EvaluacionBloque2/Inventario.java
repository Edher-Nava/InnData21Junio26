package EvaluacionBloque2;

import java.util.ArrayList;
import java.util.List;

public class Inventario<T extends Producto> {
    // Atributos
    List<T> productos = new ArrayList<>();

    // Métodos para agregar y eliminar productos del inventario
    // Método agregar
    public void agregarProducto(T producto) {
        productos.add(producto);
        System.out.println("Prodcuto agregado al inventario: " + producto.getNombre());
    }

    // Método eliminar
    public void eliminarProducto(T producto) {
        if (productos.remove(producto)) {
            System.out.println("Producto eliminado: " + producto.getNombre());
        } else {
            System.out.println("El producto no se encontró en el inventario.");
        }
    }

    // Método para mostrar los productos actuales en el invetario
    public void listarInventario(T producto) {
        System.out.println("***REPORTE DE INVENTARIO***");
        System.out.println("Total de productos: " + productos.size());
        System.out.println("***********************");

        for (T t : productos) {
            producto.mostrarProducto();
        }
        System.out.println("*****************************");
    }
}
