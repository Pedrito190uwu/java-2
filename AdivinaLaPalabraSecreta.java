
import java.util.Scanner;

public class  AdivinaLaPalabraSecreta {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String secreta = "java";
        String intento = "";

        System.out.println(" Juego: Adivina la palabra ");

        while (!intento.equals(secreta)) {
            System.out.print("Ingrese su intento= ");
            intento = scan.nextLine();

            if (!intento.equals(secreta)) {
                System.out.println("Error intentelo de nuevo");
            }
        }

        System.out.println("es Correcto= " + secreta);

        scan.close();
    }
}