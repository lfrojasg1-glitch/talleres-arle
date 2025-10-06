import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean esVip;
        boolean tieneCupon;
        System.out.print("¿Eres VIP? (true/false): ");
        esVip = sc.nextBoolean();
        System.out.print("¿Tienes cupón? (true/false): ");
        tieneCupon = sc.nextBoolean();
        if (esVip && tieneCupon) {
            System.out.println("Aplicas para descuento.");
        } else {
            System.out.println("Cliente regular.");
        }
    }
}

