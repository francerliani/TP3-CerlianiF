package resol.CerlianiF;
import java.util.Scanner;

public class Ejercicio2 {
    public static void ejecutar() {
        Scanner leer = new Scanner(System.in);
        System.out.print("De cuanto queres la matriz? ");
        int n = leer.nextInt();
        int[][] mat = new int[n][n];

        // Llenar con aleatorios del 1 al 100
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = (int) (Math.random() * 100 + 1);
            }
        }

        int s1 = sumaPrincipal(mat);
        int s2 = sumaSecundaria(mat);

        System.out.println("Suma diagonal 1: " + s1);
        System.out.println("Suma diagonal 2: " + s2);
        System.out.println("La mayor es: " + Math.max(s1, s2));
    }

    public static int sumaPrincipal(int[][] m) {
        int suma = 0;
        for (int i = 0; i < m.length; i++) {
            suma = suma + m[i][i];
        }
        return suma;
    }

    public static int sumaSecundaria(int[][] m) {
        int suma = 0;
        int n = m.length;
        for (int i = 0; i < n; i++) {
            suma = suma + m[i][n - 1 - i];
        }
        return suma;
    }
}
