package resol.CerlianiF;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Ejercicio4 {
    public static void ejecutar() {
        Scanner leer = new Scanner(System.in);
        
        System.out.println("Primera fecha (año-mes-dia, ej: 2023-05-10):");
        String f1String = leer.next();
        LocalDate fecha1 = LocalDate.parse(f1String);
        
        System.out.println("Segunda fecha (año-mes-dia):");
        String f2String = leer.next();
        LocalDate fecha2 = LocalDate.parse(f2String);

        if (fecha1.isBefore(fecha2)) {
            long dias = calcularDiferencia(fecha1, fecha2);
            System.out.println("Hay " + dias + " dias entre medio.");
        } else {
            System.out.println("Error: la primera fecha tiene que ser antes que la segunda.");
        }
    }

    public static long calcularDiferencia(LocalDate inicio, LocalDate fin) {
        // ChronoUnit es lo que pide el PDF
        long d = ChronoUnit.DAYS.between(inicio, fin);
        return d;
    }
}
