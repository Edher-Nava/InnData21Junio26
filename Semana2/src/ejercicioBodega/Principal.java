package ejercicioBodega;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int opcion = 0;

        Bodega<Articulos> bodega = new Bodega<>();
        System.out.println("""
                ***Menú***
                1.- Agregar nuevo articulo
                2.- Editar datos de un articulo
                3.- Buscar por código de barras
                4.- Eliminar articulo
                5.- Buscar por nombre
                6.- Mostrar articulos disponibles
                7.- Buscar por id
                8.- Salir
                """);
        opcion = input.nextInt();

        //while (opcion != 8) {
            switch (opcion) {
                case 1:
                    Articulos articulo = new Articulos();
                    System.out.println("Cuál es el ID: ");
                    articulo.setId(input.nextInt());
                    input.nextLine();
                    System.out.println("Cuál es el nombre: ");
                    articulo.setNombre(input.nextLine());
                    System.out.println("Cuál es el código de barras: ");
                    articulo.setCodigoDeBarras(input.nextInt());
                    System.out.println("Cuál es el precio: ");
                    articulo.setPrecio(input.nextInt());
                    System.out.println("Cuál es la existencia: ");
                    articulo.setExistencia(input.nextLine());
                    bodega.add(articulo);
                    break;
                case 2:
                    System.out.println("Mostrando lista");
                    bodega.add(new Articulos(123, "Llanta", 987456, 800, "En stock"));
                    System.out.println(bodega.getArticulos().stream().map(n -> n.getId() + " " + n.getNombre()).toList());
                    //System.out.println("Articulo: " + bodega);
                    break;
                //case 8 :
                //    System.out.println("Hasta luego");
                //    //opcion = 8;
                //    break;
                default:
                    System.out.println("Opcion no valida");
            }
        //}
    }
}
