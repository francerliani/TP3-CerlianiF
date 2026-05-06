package resol.CerlianiF;
import java.util.Scanner;

public class Ejercicio3 {
    public static void ejecutar() {
        Scanner leer = new Scanner(System.in);
        
        System.out.print("Escribí una frase: ");
        String frase = leer.nextLine();
        System.out.print("¿Qué letra buscamos?: ");
        char letra = leer.next().charAt(0);

        double porc = buscarLetra(frase, letra);
        System.out.println("El porcentaje de esa letra es: " + porc + "%");
    }

    public static double buscarLetra(String texto, char l) {
        // Pasamos todo a minúscula para que sea más fácil comparar
        String min = texto.toLowerCase();
        char letraMin = Character.toLowerCase(l);
        int contador = 0;

        System.out.print("La letra está en las posiciones: ");
        for (int i = 0; i < min.length(); i++) {
            if (min.charAt(i) == letraMin) {
                System.out.print(i + " ");
                contador++;
            }
        }
        System.out.println(); // un salto de línea

        // Calculamos el porcentaje
        double resultado = (double) contador / min.length() * 100;
        return resultado;
    }
}
