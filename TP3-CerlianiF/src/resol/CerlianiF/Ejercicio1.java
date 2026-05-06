package resol.CerlianiF;

import java.util.Scanner;

public class Ejercicio1 {

    public static void ejecutar() {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.println("ingrese 10 números:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        // Llamamos al método estático para calcular el promedio
        double promedio = calcularPromedioPrimos(numeros);

        if (promedio > 0) {
            System.out.println("El promedio de los números primos ingresados es: " + promedio);
        } else {
            System.out.println("No se encontraron números primos para promediar.");
        }
    }

    // Método estático para verificar si es primo 
    public static boolean esPrimo(int n) {
        if (n <= 1) return false;
        // Optimizado con Math.sqrt
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Método estático para calcular el promedio de primos (Consigna)
    public static double calcularPromedioPrimos(int[] arr) {
        int suma = 0;
        int contador = 0;

        for (int num : arr) {
            if (esPrimo(num)) {
                suma += num;
                contador++;
            }
        }

        // Evitamos la división por cero
        return (contador == 0) ? 0 : (double) suma / contador;
    }
}
