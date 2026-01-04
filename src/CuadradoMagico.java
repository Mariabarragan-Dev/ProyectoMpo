import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class CuadradoMagico {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce el tamaño de la matriz (n): ");
        int n = scanner.nextInt();

        int intentos = 0;
        int[][] matriz;

        System.out.println("Buscando cuadrado mágico...");

        do {
            intentos++;
            matriz = generarMatrizAleatoria(n);
        } while (!esCuadradoMagico(matriz, n));


        System.out.println("\n Cuadrado mágico");
        mostrarMatriz(matriz, n);

        int constanteMagica = calcularSumaFila(matriz, 0, n);
        System.out.println("\nConstante mágica: " + constanteMagica);
        System.out.println("Intentos realizados: " + intentos);

        scanner.close();
    }


    public static int[][] generarMatrizAleatoria(int n) {
        int[][] matriz = new int[n][n];


        ArrayList<Integer> numeros = new ArrayList<>();
        for (int i = 1; i <= n * n; i++) {
            numeros.add(i);
        }


        Collections.shuffle(numeros);


        int indice = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = numeros.get(indice);
                indice++;
            }
        }

        return matriz;
    }


    public static boolean esCuadradoMagico(int[][] matriz, int n) {

        int sumaEsperada = calcularSumaFila(matriz, 0, n);


        for (int i = 0; i < n; i++) {
            if (calcularSumaFila(matriz, i, n) != sumaEsperada) {
                return false;
            }
        }


        for (int j = 0; j < n; j++) {
            if (calcularSumaColumna(matriz, j, n) != sumaEsperada) {
                return false;
            }
        }

        if (calcularSumaDiagonalPrincipal(matriz, n) != sumaEsperada) {
            return false;
        }

        if (calcularSumaDiagonalSecundaria(matriz, n) != sumaEsperada) {
            return false;
        }

        return true;
    }

    public static int calcularSumaFila(int[][] matriz, int fila, int n) {
        int suma = 0;
        for (int j = 0; j < n; j++) {
            suma += matriz[fila][j];
        }
        return suma;
    }


    public static int calcularSumaColumna(int[][] matriz, int columna, int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            suma += matriz[i][columna];
        }
        return suma;
    }

    public static int calcularSumaDiagonalPrincipal(int[][] matriz, int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            suma += matriz[i][i];
        }
        return suma;
    }

    public static int calcularSumaDiagonalSecundaria(int[][] matriz, int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            suma += matriz[i][n - 1 - i];
        }
        return suma;
    }


    public static void mostrarMatriz(int[][] matriz, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%4d", matriz[i][j]);
            }
            System.out.println();
        }
    }
}