import java.util.Scanner;

public class capacidadDeTrabajo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("""
                En este programa vamos a vaidar tu disponibilidad para trabajar dependiendo de tu edad y sexo.
                Por favor, ingresa tu sexo (M para masculino, F para femenino): 
                 """);
        char sexo = sc.next().charAt(0);

        System.out.println("Ahora, por favor ingresa tu edad: ");
        int edad = sc.nextInt();

        switch (sexo) {
            case 'M', 'm' -> {
                String respuesta = (edad >= 18 && edad <= 68) ? "Como hombre estás dentro del rango de edad laboral. Puedes trabajar." : "No estás en edad laboral.";
                System.out.println(respuesta);
                /*if (edad >= 18 && edad <= 68) {
                    System.out.println("Como hombre estás dentro del rango de edad laboral. Puedes trabajar.");
                } else {
                    System.out.println("No estás en edad laboral.");
                }*/
            }
            case 'F', 'f' -> {
                String respuesta = (edad >= 18 && edad <= 60) ? "Como mujer estás dentro del rango de edad laboral. Puedes trabajar." : "No estás en edad laboral.";
                System.out.println(respuesta);
                /*if (edad >= 18 && edad <= 60) {
                    System.out.println("Como mujer estás dentro del rango de edad laboral. Puedes trabajar.");
                } else {
                    System.out.println("No estás en edad laboral.");
                }*/
            }
            default -> System.out.println("Dato para sexo no válido.");
        }
    }
}
