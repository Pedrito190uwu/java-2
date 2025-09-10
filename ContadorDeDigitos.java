
import java.util.Scanner;

public class  ContadorDeDigitos {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println(" Contador de digitos ");
        System.out.print("Ingrese un numero= ");
        int num = scan.nextInt();

        int contador = 0;
        int copia = num;

        while (copia > 0) {
            copia = copia / 10;
            contador++;
        }

        System.out.println("El numero " + num + " tiene " + contador + " dígitos");

        scan.close();
    }
}