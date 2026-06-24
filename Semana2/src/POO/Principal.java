package POO;

public class Principal {
    public static void main(String[] args) {
        // Instanciar (crear un objeto de) la clase Gato
        /*Gato gatito = new Gato("Michi", "Macho", "Mestizo", "Atigrado", 4);
        //gatito.emitirSonido();
        gatito.correr();*/
        //gatito.trepar();
        //gatito.comer();

        // Instancia de la clase Perro
        /*Perro perro = new Perro("Coffy", 10, "Café", "Macho", "Labarador");
        //perro.emitirSonido();
        perro.correr();*/
        //perro.morder();

        // Instancia de la clase Loro
        /*Loro loro = new Loro("Pepe", 1, "Verde");
        loro.correr();*/

        // Instancia de la clase Jefe
        /*Jefe jefe= new Jefe("Edher", "Hombre", 31, "Lider Técnico", 1730565, 60000, "Soporte", "Debugeo");
        jefe.mostrarDatos();*/

        // Instancia de la clase SobrecargaMetodos
        /*SobrecargaMetodos sobrecargaMetodos = new SobrecargaMetodos("Casio", 300.0);
        System.out.println(sobrecargaMetodos.sumar(2.5, 3.4, 1.5));*/

        // Instancia de la clases Delfin y Raton

        Delfin miDelfin = new Delfin();
        System.out.println(miDelfin.reproducirse());
        System.out.println(miDelfin.defenderse());
        System.out.println(miDelfin.huir());

        Raton miRaton = new Raton();
        System.out.println(miRaton.reproducirse());
        System.out.println(miRaton.defenderse());
        System.out.println(miRaton.huir());
    }
}
