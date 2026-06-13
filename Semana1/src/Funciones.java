import java.util.Scanner;
/* Programa que muestra la diferencia entre un método static y un método asociado a POO.
* Tambien muestra el funcionamiento del varargs. */
public class Funciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        int num1 = sc.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int num2 = sc.nextInt();

        System.out.println(suma(num1, num2));

        // Para llamar a un método no estático, es necesario crear una instancia de la clase.
        // En este caso, creamos un objeto de la clase Funciones para llamar al método sumar().
        // Si intentamos llamar al método sumar() sin crear una instancia, obtendremos un error de compilación.
        Funciones funcion = new Funciones();
        funcion.sumar();

        // Llamada al método static con varargs para sumar varios números y mostrar un mensaje antes de la suma.
        System.out.println(suma("Sumando varios numeros:", 1.5, 2.5, 3.0));
    }

    // Método static o función static: es un método que pertenece a la clase y no a una instancia de la clase.
    // Se puede llamar sin crear un objeto de la clase.
    // Se utiliza para realizar tareas que no dependen de los datos de una instancia específica.
    static int suma(int nu1, int nu2) {
        return nu1 + nu2;
    }

    // Método static con varargs (Variable Arguments): permite pasar un número variable de argumentos del mismo tipo al método.
    // En este caso, el método suma puede recibir cualquier cantidad de números de tipo double y los suma.
    // El mensaje se muestra antes de realizar la suma de los números.
    static double suma(String mensaje, double... numeros) {
        System.out.println(mensaje);
        double s = 0;
        for (double num : numeros) {
            s += num;
        }
        return s;
    }

    // Método asociado a POO: es un método que pertenece a una instancia de la clase y se llama a través de un objeto.
    public void sumar() {
        System.out.println("Estamos sumando...");
    }
}
