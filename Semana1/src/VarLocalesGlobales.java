public class VarLocalesGlobales {
    public static void main(String[] args) {
        int variableGlobal = 10; // Variable global, accesible en todo el método main
        for (int i = 0; i < 10; i++ ) {
            System.out.println(variableGlobal);
            System.out.println(i);
        }
        System.out.println(variableGlobal);
        //System.out.println(i); // Error: la variable i no es accesible fuera del bucle for
    }
}
