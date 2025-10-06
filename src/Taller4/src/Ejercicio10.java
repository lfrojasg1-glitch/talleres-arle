import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese número de items: ");
        int items = sc.nextInt();
        double total = 0.0;
        if (items > 0) {
            for (int i = 1; i <= items; i++) {
                System.out.print("Precio del item " + i + ": ");
                double precio = sc.nextDouble();
                if (precio > 50) {
                    precio = precio * 0.9;
                    System.out.println("Descuento aplicado");
                } else if (precio <= 0) {
                    System.out.println("Precio inválido, omitiendo");
                    precio = 0;
                }
                total += precio;
            }
            System.out.println("Total a pagar: " + total);
        } else {
            System.out.println("Items inválidos");
        }
        sc.close();
    }
}