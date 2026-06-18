package POO;

public class Principal {
    public static void main(String[] args) {
        // Instanciar (crear un objeto de) la clase Gato
        Gato gatito = new Gato("Negro", "Macho", "Mestizo", 4);
        gatito.maullar();
        gatito.trepar();
    }
}
