import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        int numero;
        int factorial = 1;
        System.out.println("ingrese su numero");
        Scanner sc = new Scanner(System.in);
        numero = sc.nextInt();
        for (int i = numero; i > 1; i--) {
            factorial = factorial * i;
        }
        System.out.println("el resultado es: " + factorial);
    }
}

