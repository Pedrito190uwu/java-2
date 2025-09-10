
import java.util.Scanner;

public class  NumeroPrimo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println(" verifiar de numero primo ");
        System.out.print("Escriba un numero= ");
        int num = scan.nextInt();

        int divisores = 0;

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                divisores++;
            }
        }

        if (divisores == 2) {
            System.out.println(num + " es primo");
        } else {
            System.out.println(num + " no es primo");
        }

        scan.close();
    }
}