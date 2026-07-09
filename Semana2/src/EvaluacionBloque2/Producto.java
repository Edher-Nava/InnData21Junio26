package EvaluacionBloque2;

public interface Producto {
    String getNombre();
    Double getPrecio();
    String getCodigo();
    String getDescripcion();

    // Método firma para mostrar los detalles del producto
    void mostrarProducto();
}
