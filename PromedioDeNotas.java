
import java.util.Scanner;

public class  PromedioDeNotas {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println(" ingrese 5 notas ");
        double suma = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Ingrese la nota " + i + ": ");
            double nota = scan.nextDouble();
            suma = suma + nota;
        }

        double promedio = suma / 5;
        System.out.println("Su promedio es: " + promedio);

        if (promedio >= 3) {
            System.out.println("Aprobo");
        } else {
            System.out.println("reprobo");
        }

        scan.close();
    }
}