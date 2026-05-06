package resol.CerlianiF;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("--- MENU TP3 ---");
            System.out.println("1. Ejercicio 1");
            System.out.println("2. Ejercicio 2");
            System.out.println("3. Ejercicio 3");
            System.out.println("4. Ejercicio 4");
            System.out.println("5. Ejercicio 5");
            System.out.println("6. Ejercicio 6");
            System.out.println("0. Salir");
            System.out.print("Elegi uno: ");
            opcion = leer.nextInt();

            if (opcion == 1) {
                Ejercicio1.ejecutar();
            } else if (opcion == 2) {
                Ejercicio2.ejecutar();
            } else if (opcion == 3) {
                Ejercicio3.ejecutar();
            } else if (opcion == 4) {
                Ejercicio4.ejecutar();
            } else if (opcion == 5) {
                Ejercicio5.ejecutar();
            } else if (opcion == 6) {
                Ejercicio6.ejecutar();
            }
        }
    }
}
