import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class ColeccionesMapsDatosPersonales {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String dato;

        Map <String, String> datosPersonales = new LinkedHashMap<>();

        System.out.print("""
                Acontinuación, le vamos a pedir que ingrese ciertos datos personales.
                Comience ingresando su nombre: """);
        datosPersonales.put("Nombre", dato = input.nextLine());
        System.out.print("Ingrese su edad: ");
        datosPersonales.put("Edad", dato = input.nextLine());
        System.out.print("Ingrese su sexo: ");
        datosPersonales.put("Sexo", dato = input.nextLine());
        System.out.print("Ingrese su correo: ");
        datosPersonales.put("Correo", dato = input.nextLine());

        // for (String m : datosPersonales.keySet()) { }

        System.out.println(datosPersonales);
    }
}
