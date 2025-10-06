import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        int numero;
        int contador = 0;
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese un número entero:");
        numero = sc.nextInt();

        while (numero != 0) {
            numero = numero / 10;
            contador = contador + 1;
        }

        System.out.println("Número de dígitos: " + contador);
    }
}