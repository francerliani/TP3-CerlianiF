package resol.CerlianiF;
import java.util.Scanner;

public class Ejercicio6 {
    public static void ejecutar() {
        Scanner leer = new Scanner(System.in);
        
        System.out.print("Palabra a cifrar: ");
        String palabra = leer.next();
        System.out.print("Desplazamiento (numero): ");
        int salto = leer.nextInt();

        String finalCifrado = cifrar(palabra, salto);
        System.out.println("Resultado: " + finalCifrado);
    }

    public static String cifrar(String texto, int s) {
        String resultado = "";
        
        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);
            // Le sumamos el salto a la letra
            char nuevaLetra = (char) (letra + s);

            // Si se pasa de la 'z', vuelve a la 'a' (esto es lo circular)
            if (nuevaLetra > 'z') {
                nuevaLetra = (char) (nuevaLetra - 26);
            }
            
            resultado = resultado + nuevaLetra;
        }
        return resultado;
    }
}
