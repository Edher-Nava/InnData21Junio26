import java.util.Scanner;
/* Programa que calcula el Índice de Masa Corporal (IMC) de una persona.
* Formula: peso en kg entre la estatura en metros al cuadrado kg/m^2*/
public class IMC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("""
                En este programa se calculará el Índice de Masa Corporal (IMC) de una persona.
                Ingresa tu peso en kg: """);
        double peso = sc.nextDouble();
        System.out.print("Ingresa tu estatura en metros: ");
        double estatura = sc.nextDouble();
        double imc = calcularIMC(peso, estatura);
        System.out.printf("Tu Índice de Masa Corporal (IMC) es: %.2f", imc);
    }

    static double calcularIMC(double peso, double estatura) {
        return peso / (estatura * estatura);
    }
}
