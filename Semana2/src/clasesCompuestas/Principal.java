package clasesCompuestas;

public class Principal {
    public static void main(String[] args) {
        /*Motor motor1 = new Motor(4, 2, "210 hp");
        Automovil automovil1 = new Automovil("Rojo", "Mazda", "Mazda 3", motor1);
        automovil1.mostrar();*/

        Procesador procesador = new Procesador("Qualcom SnapDragon 8 Gen 2", "3.36GHz");
        Memoria memoria = new Memoria("1TB", "12GB");
        Celular celular = new Celular("Samsung", "Galaxy S23 Ultra", "Gris grafito", 17999.9, "6.8in", procesador, memoria);
        celular.mostrar();
    }
}
