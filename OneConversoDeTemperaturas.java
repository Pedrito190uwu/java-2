
import java.util.Scanner;

public class  OneConversoDeTemperaturas {
   public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println(" Conversor de Temperaturas ");
        System.out.print("Escriba la temperatura en °C= ");
        double celsius = scan.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;

        System.out.println("En Fahrenheit: " + fahrenheit + " °F");
        System.out.println("En Kelvin: " + kelvin + " K");

        scan.close();
    }
}