import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double precioBase;
        String categoria;
        double iva = 0;
        double total = 0;
        System.out.print("Escribir precio base: ");
        precioBase = sc.nextDouble();
        sc.nextLine();
        System.out.print("Escribir categoría de alimentos (alimentos/electronicos/ropa): ");
        categoria = sc.nextLine().toLowerCase();
        switch (categoria) {
            case "alimentos":
                iva = 0.05;
                break;
            case "electronicos":
                iva = 0.19;
                break;
            case "ropa":
                iva = 0.10;
                break;
            default:
                System.out.println("Categoría inválida.");
        }
        if (iva > 0) {
            total = precioBase * (1 + iva);
            System.out.println("Total con IVA: " + total);
        }
    }
}