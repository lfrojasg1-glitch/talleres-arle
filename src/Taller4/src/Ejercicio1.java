

import java.util.Scanner;

public class Ejercicio1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String tipo;
        int meses;
        double costoMensual = 100;
        double total = 0;

        System.out.println("Ingrese el tipo de suscripción (mensual/anual): ");
        tipo = sc.nextLine();
        System.out.println("Ingrese número de meses: ");
        meses = sc.nextInt();

        if (meses > 0) {
            if (tipo.equals("anual")) {
                for (int i = 1; i <= meses; i++) {
                    total = total + costoMensual;
                }
                if (meses >= 12) {
                    total = total * 0.9;
                }
                System.out.println("Costo total: " + total);
            } else if (tipo.equals("mensual")) {
                for (int i = 1; i <= meses; i++) {
                    total = total + costoMensual;
                }
                System.out.println("Costo total: " + total);
            } else {
                System.out.println("Tipo de suscripción no válido");
            }
        } else {
            System.out.println("Meses inválidos");
        }
    }
}