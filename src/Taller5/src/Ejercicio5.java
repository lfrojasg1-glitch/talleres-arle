import java.util.Scanner;

public class Ejercicio5 {
    public static int calcularFactorial(int numero) {
        if (numero < 0) {
            return -1;
        }
        int factorial = 1;
        for (int i = 1; i <= numero; i++) {
            factorial = factorial * i;
        }
        return factorial;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int resultado;
        System.out.print("Ingrese un numero: ");
        numero = sc.nextInt();
        resultado = calcularFactorial(numero);
        if (resultado == -1) {
            System.out.println("Error: No se puede calcular factorial de numero negativo");
        }else  {
            System.out.println("El factorial de " + numero + " es: " + resultado);
        }

    }
}