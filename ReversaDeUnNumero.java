
import java.util.Scanner;

public class  ReversaDeUnNumero {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Numeero al revez");
        System.out.print("Escriba un número= ");
        int num = scan.nextInt();
        int reversa = 0;

        while (num > 0) {
            int digito = num % 10;
            reversa = reversa * 10 + digito;
            num = num / 10;
        }

        System.out.println("Numero al revez: " + reversa);

        scan.close();
    }
}