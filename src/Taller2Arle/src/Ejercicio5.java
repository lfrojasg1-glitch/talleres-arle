import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa el valor en COP: ");
        double cop = sc.nextDouble();
        System.out.println("Elige moneda destino:");
        System.out.println("1 = USD");
        System.out.println("2 = EUR");
        System.out.println("3 = CLP");
        int opcion = sc.nextInt();
        double tasa = 0;
        String moneda = "";
        switch (opcion) {
            case 1:
                tasa = 0.00026;
                moneda = "USD";
                break;
            case 2:
                tasa = 0.00024;
                moneda = "EUR";
                break;
            case 3:
                tasa = 0.23;
                break;
            default:
                System.out.println("Opción inválida.");
        }
        if (!moneda.equals("")) {
            double resultado = cop * tasa;
            System.out.println("Resultado: " + resultado + " " + moneda);
        }
    }
}
