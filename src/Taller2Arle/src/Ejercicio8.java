import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String tipoVehiculo;
        int tarifaPorHora = 0;
        int horasEstacionadas;
        int total;
        System.out.println("Seleccione el tipo de vehiculo (moto/auto/camion): ");
        tipoVehiculo = sc.nextLine();
        switch (tipoVehiculo) {
            case "moto":
                tarifaPorHora = 2000;
                System.out.println("moto" + tarifaPorHora);
                break;
            case "camion":
                tarifaPorHora = 10000;
                System.out.println("camion" + tarifaPorHora);
                break;
            case "auto":
                tarifaPorHora = 7000;
                System.out.println("auto" + tarifaPorHora);
                break;
            default:
                System.out.println("tipo de vehiculo no valido");
        }
        if (tarifaPorHora > 0) {
            Scanner sc2 = new Scanner(System.in);
            System.out.println("escriba cuantas horas lleva estacionado");
            horasEstacionadas = sc2.nextInt();
            total = horasEstacionadas * tarifaPorHora;
            System.out.println("total" + total);
        }

    }
}