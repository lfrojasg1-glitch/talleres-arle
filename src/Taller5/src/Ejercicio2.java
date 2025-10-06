import java.util.Scanner;

public class Ejercicio2 {
    public static String parImpar(int numero) {
        if (numero % 2 == 0) {
            return "es par";
        } else {
            return "es impar";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        String resultado;
        System.out.println("Ingrese un número: ");
        numero = sc.nextInt();
        resultado = parImpar (numero);
        System.out.println(resultado);

    }
}