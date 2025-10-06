import java.util.Scanner;

public class Ejercicio1 {

    public static double calcularDescuento(double montoCompra) {
        double descuento;
        double precioFinal;

        if (montoCompra > 100000) {
            descuento = montoCompra * 0.15;
        } else if (montoCompra >= 50000) {
            descuento = montoCompra * 0.10;
        } else {
            descuento = montoCompra * 0.05;
        }
        precioFinal = montoCompra - descuento;
        return precioFinal;
    }
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double montoCompra;
        double resultado;
        System.out.println("ingresa el monto de la compra: ");
        montoCompra = leer.nextDouble();
        resultado = calcularDescuento(montoCompra);
        System.out.println("el resultado es: " + resultado);
    }
}