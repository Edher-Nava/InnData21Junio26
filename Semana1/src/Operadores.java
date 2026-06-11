public class Operadores {
    public static void main(String[] args) {

        double resul;
        System.out.println("Resultado de 1+3*5 = "+ (1+3*5));
        System.out.println("Resultado de (6/3)*5+(6/3) = "+ ((6/3)*5+(6/3)));
        System.out.println("Resultado de ((5+6)*7-3)+5 = "+ (((5+6)*7-3)+5));
        resul = ((Math.pow((3+2), 2))+10/2)/6;
        System.out.println("Resultado de ((3+2)^2+10/2)/6 = " + resul);
        // resul = (double) (6 * 5) /9+6; // Resultado 9.3333 antes casteado a double
        resul = 6.0*5.0/9.0+6.0; // Resultado 9.3333 al usar números decimales, no es necesario el casteo
        System.out.println("Resultado de 6*5/9+6 = " + resul);
        System.out.println("Resultado de (5+3)-3*(9-8)*4 = " + ((5+3)-3*(9-8)*4));
    }
}
