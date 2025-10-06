import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero1 = 0;
        int numero2 = 0;
        char operador;
        double resultado = 0;
        System.out.println("ingresa un numero");
        numero1 = sc.nextInt();
        System.out.println("ingresa otro numero");
        numero2 = sc.nextInt();
        System.out.println("ingresa el operador (+,-,*,/");
        operador = sc.next().charAt(0);
        switch (operador) {
            case '+':
                resultado = numero1 + numero2;
                System.out.println("resultado = " + resultado);
                break;
            case '-':
                resultado = numero1 - numero2;
                System.out.println("resultado = " + resultado);
                break;
            case '*':
                resultado = numero1 * numero2;
                System.out.println("resultado = " + resultado);
                break;
            case '/':
                resultado = numero1 / numero2;
                System.out.println("resultado = " + resultado);
                break;
            default:
                System.out.println("operador invalido");

        }
    }
}
