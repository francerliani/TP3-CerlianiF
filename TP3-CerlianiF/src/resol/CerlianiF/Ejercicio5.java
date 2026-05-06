package resol.CerlianiF;
import java.util.Scanner;

public class Ejercicio5 {
    public static void ejecutar() {
        Scanner leer = new Scanner(System.in);
        System.out.print("Mete un numero perri: ");
        int n = leer.nextInt();
        
        String resultado = convertirABinario(n);
        System.out.println("En binario es: " + resultado);
    }

    public static String convertirABinario(int decimal) {
        if (decimal == 0) return "0";
        
        String binario = "";
        while (decimal > 0) {
            int resto = decimal % 2;
            // Al poner 'resto + binario' lo va armando al revés solo
            binario = resto + binario; 
            decimal = decimal / 2;
        }
        return binario;
    }
}
