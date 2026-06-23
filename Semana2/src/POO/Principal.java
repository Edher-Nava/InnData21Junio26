package POO;

public class Principal {
    public static void main(String[] args) {
        // Instanciar (crear un objeto de) la clase Gato
        /*Gato gatito = new Gato("Michi", "Macho", "Mestizo", "Atigrado", 4);
        gatito.emitirSonido();
        gatito.trepar();
        gatito.comer();*/

        // Instancia de la clase Perro
        /*Perro perro = new Perro("Coffy", 10, "Café", "Macho", "Labarador");
        perro.emitirSonido();
        perro.morder();*/

        // Instancia de la clase Jefe
        /*Jefe jefe= new Jefe("Edher", "Hombre", 31, "Lider Técnico", 1730565, 60000, "Soporte", "Debugeo");
        jefe.mostrarDatos();*/

        // Instancia de la clase SobrecargaMetodos
        SobrecargaMetodos sobrecargaMetodos = new SobrecargaMetodos("Casio", 300.0);
        System.out.println(sobrecargaMetodos.sumar(2.5, 3.4, 1.5));
    }
}
