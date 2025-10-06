import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String tipoEnvio;
        int costoFijo;
        System.out.println("Seleccione el tipo de envio (estandar/internacional/express): ");
        tipoEnvio = sc.nextLine();
        switch (tipoEnvio) {
            case "estandar":
                costoFijo = 10000;
                System.out.println("estandar" + costoFijo);
                break;
            case "internacional":
                costoFijo = 20000;
                System.out.println("internacional" + costoFijo);
                break;
            case "express":
                costoFijo = 30000;
                System.out.println("express" + costoFijo);
                break;
            default:
                System.out.println("envio no valido");
        }
    }
}
