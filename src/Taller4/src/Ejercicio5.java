import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        double num1, num2, resultado = 0;

        do {
            System.out.println("1: Sumar, 2: Restar, 3: Multiplicar, 4: Salir");
            opcion = sc.nextInt();

            if (opcion >= 1 && opcion <= 3) {
                System.out.println("Ingrese primer número: ");
                num1 = sc.nextDouble();

                System.out.println("Ingrese segundo número: ");
                num2 = sc.nextDouble();

                if (opcion == 1) {
                    resultado = num1 + num2;
                } else if (opcion == 2) {
                    resultado = num1 - num2;
                } else {
                    resultado = num1 * num2;
                }

                System.out.println("Resultado: " + resultado);

            } else if (opcion != 4) {
                System.out.println("Opción inválida");
            }

        } while (opcion != 4);

        System.out.println("Calculadora finalizada.");
    }
}
