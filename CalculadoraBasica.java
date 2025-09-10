
import java.util.Scanner;

public class  CalculadoraBasica {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println(" Calculadora basica ");
        System.out.print("Ingrese el primer numero= ");
        double num1 = scan.nextDouble();

        System.out.print("ingrese el segundo número= ");
        double num2 = scan.nextDouble();

        System.out.print("Ingrese la operacion + - * / = ");
        char op = scan.next().charAt(0);

        if (op == '+') {
            System.out.println("Resultado: " + (num1 + num2));
        } else if (op == '-') {
            System.out.println("Resultado: " + (num1 - num2));
        } else if (op == '*') {
            System.out.println("Resultado: " + (num1 * num2));
        } else if (op == '/') {
            System.out.println("Resultado: " + (num1 / num2));
        } else {
            System.out.println("Error no reconocida.");
        }

        scan.close();
    }
}