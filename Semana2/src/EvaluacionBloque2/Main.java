package EvaluacionBloque2;

public class Main {
    public static void main(String[] args) {
        // Instancia de los productos y categorias para la libreria
        System.out.println("***Creando productos***");

        // Libro
        ProductoLibro libro1 = new ProductoLibro(
                "LIB-001",
                "Java 21 InnData",
                "Guía avanzada de programación en Java",
                950.50,
                "InnData Press",
                "InnData Editorial"
        );

        // Novela
        ProductoLibro libro2 = new ProductoLibro(
                "LIB-002",
                "Cien Años de Soledad",
                "Obra cumbre del realismo mágico",
                450.00,
                "Gabriel Garcia Marquez",
                "Editorial Sudamericana"
        );

        // Revista
        ProductoRevista revista1 = new ProductoRevista(
                "REV-001",
                "National Geographic",
                "Especial: Secretos del Océano",
                120.00,
                "Mensual",
                "07/2026"
        );

        // Crear categorias y agregar productos a ellas
        System.out.println("***Configurando Categorías***");

        Categoria catTecnologiaYCiencia = new Categoria();
        Categoria catLiteratura = new Categoria();

        // Polimorfismo: categoría acepta tanto libros como revistas
        catTecnologiaYCiencia.agregarProducto(libro1);
        catTecnologiaYCiencia.agregarProducto(revista1);

        catLiteratura.agregarProducto(libro2);

        // Configurar libreria
        System.out.println("***Armando la Librería***");

        Libreria miLibreria = new Libreria();

        // Ligamos las secciones a nuestro negocio
        miLibreria.agregarCategoria(catTecnologiaYCiencia);
        miLibreria.agregarCategoria(catLiteratura);

        // Clase genérica Iventario para manejar el inventario de productos en bodega
        System.out.println("***Gestión en inventario***");

        // Creamos un inventario que acepta cualquier producto
        Inventario<Producto> inventarioGeneral = new Inventario<>();

        inventarioGeneral.agregarProducto(libro1);
        inventarioGeneral.agregarProducto(libro2);
        inventarioGeneral.agregarProducto(revista1);

        // Se muestran los resutlados finales
        // Muestra la estructura por categorías usando la Librería
        miLibreria.mostrarCategorias();

        // Muestra el inventario en bodega usando la calse genérica Inventario
        inventarioGeneral.listarInventario(libro1);
    }
}