
import java.util.Scanner;

public class  ContadorDeVocalesYConsonantes {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println(" Contador de vocales y consonantes ");
        System.out.print("Ingrese una palabra= ");
        String palabra = scan.nextLine().toLowerCase();

        int vocales = 0;
        int consonantes = 0;

        for (int i = 0; i < palabra.length(); i++) {
            char c = palabra.charAt(i);
            if (c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
                vocales++;
            } else {
                consonantes++;
            }
        }

        System.out.println("La palabra tiene " + vocales + " vocales y " + consonantes + " consonantes");

        scan.close();
    }
}