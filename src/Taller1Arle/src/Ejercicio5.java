import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean esPremium;
        esPremium = true;
        double monto;
        monto = 27.99;
        System.out.println("tienes membresia premium? (True/false): ");
        esPremium = sc.nextBoolean();
        System.out.println("monto de la compra");
        monto = sc.nextDouble();
        if (esPremium && monto >= 50) {
            System.out.println("envio gratis ");
        } else {
            System.out.println("envio regular con costo para ti");
        }
    }
}