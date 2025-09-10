
import java.util.Scanner;

public class  ContadorDeLetrasEnFrase {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println(" Contador de letras ");
        System.out.print("Ingreese una frase= ");
        String frase = scan.nextLine().toLowerCase();

        System.out.print("¿ Que letra quieres contar= ");
        char letra = scan.next().toLowerCase().charAt(0);

        int contador = 0;

        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == letra) {
                contador++;
            }
        }

        System.out.println("La letra '" + letra + "' aparece " + contador + " veces.");

        scan.close();
    }
}