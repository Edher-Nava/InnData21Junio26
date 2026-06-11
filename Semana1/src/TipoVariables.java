public class TipoVariables {
    public static void main(String[] args) {
        byte b = 127; // Declaración de una variable de tipo byte con el valor máximo permitido
        /*Byte b = 127; // Declaración de una variable de tipo Byte con el valor máximo permitido
        b.byteValue(); // Método que devuelve el valor de la variable byte como un tipo primitivo byte*/
        System.out.println("Valor de la variable byte b: " + b);

        // Tipos de variables primitivas en Java
        short s = 32767; // Declaración de una variable de tipo short (entero corto)
        int i = 2147483647; // Declaración de una variable de tipo int (entero)
        long l = 9223372036854775807L; // Declaración de una variable de tipo long (entero largo)

        float full = 3.14f; // Declaración de una variable de tipo float (número decimal de precisión simple)
        double d = 3.14159265359; // Declaración de una variable de tipo double (número decimal de precisión doble)

        boolean bool = true; // Declaración de una variable de tipo boolean (verdadero o falso)

        char c = 255; // Declaración de una variable de tipo char (carácter único)

        System.out.println("Valor de la variable byte: " + b);
        System.out.println("Valor de la variable short: " + s);
        System.out.println("Valor de la variable int: " + i);
        System.out.println("Valor de la variable long: " + l);
        System.out.println("Valor de la variable float: " + full);
        System.out.println("Valor de la variable double: " + d);
        System.out.println("Valor de la variable boolean: " + bool);
        System.out.println("Valor de la variable char: " + c);
    }
}
