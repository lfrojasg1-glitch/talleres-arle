import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo = 1000.0;
        int opcion;
        double monto;

        do {
            System.out.println("1: Retirar, 2: Depositar, 3: Salir");
            opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.println("Ingrese monto a retirar: ");
                monto = sc.nextDouble();

                if (monto > 0 && monto <= saldo) {
                    saldo = saldo - monto;
                    System.out.println("Saldo actual: " + saldo);
                } else {
                    System.out.println("Monto inválido");
                }

            } else if (opcion == 2) {
                System.out.println("Ingrese monto a depositar: ");
                monto = sc.nextDouble();

                if (monto > 0) {
                    saldo = saldo + monto;
                    System.out.println("Saldo actual: " + saldo);
                } else {
                    System.out.println("Monto inválido");
                }

            } else if (opcion != 3) {
                System.out.println("Opción inválida");
            }

        } while (opcion != 3);

        System.out.println("Programa terminado. Saldo final: " + saldo);
    }
}
