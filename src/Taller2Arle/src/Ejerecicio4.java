import java.util.Scanner;

public class Ejerecicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double valor;
        String tipoCliente;
        double descuento;
        System.out.println("ingrese el monto de la compra:");
        valor = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Tipo de cliente:");
        tipoCliente = scanner.nextLine();
        switch (tipoCliente) {
            case "nuevo": {
                descuento = 0.05;
                break;
            }
            case "viejo": {
                descuento = 0.10;
                break;
            }
            case "vip" : {
                descuento = 0.20;
                break;
            }
            default:
                descuento = 0;
                System.out.println(" descuento no valido");
                break;
        }
        if (descuento > 0 ) {
            double total;
            total = valor - (valor * descuento);
            System.out.println(" total con descuento:"+ total );
        }
    }
}