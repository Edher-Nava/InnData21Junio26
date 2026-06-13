/* Programa que muestra el uso de matrices en Java,
una matriz es un arreglo de arreglos,
es decir, cada fila es un arreglo de enteros */
public class Matrices {
    public static void main(String[] args) {
        // La deficion de esta matriz es de 3 filas y 4 columnas, llamado arreglo de arreglos, es decir, cada fila es un arreglo de enteros
        int [][] numeros = {{5,6,7,8}, {9,10,11,12}, {13,14,15,16}};
        numeros[2][2] = 50;

        // Imprimimos la matriz usando un ciclo for anidado.
        // El primer ciclo recorre las filas y el segundo ciclo recorre los elementos de cada fila
        for (int[] fila: numeros) {
            for (int numero: fila) {
                System.out.print(numero + " ");
            }
            System.out.println();
        }
    }
}
