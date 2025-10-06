import java.util.Scanner;

public class Ejercicio7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double tempDeseada;
        int minutos;
        double tempActual = 0.0;
        int i = 1;

        System.out.println("Ingrese temperatura deseada: ");
        tempDeseada = sc.nextDouble();

        System.out.println("Ingrese minutos: ");
        minutos = sc.nextInt();

        if (minutos > 0) {
            while (i <= minutos) {
                tempActual = tempActual + 10;

                if (tempActual < tempDeseada) {
                    System.out.println("Minuto " + i + ": Calentando, temp: " + tempActual);
                } else if (tempActual > tempDeseada) {
                    System.out.println("Minuto " + i + ": Enfriando, temp: " + tempActual);
                    tempActual = tempDeseada;
                } else {
                    System.out.println("Minuto " + i + ": Temp ideal: " + tempActual);
                }

                i = i + 1;
            }
        } else {
            System.out.println("Minutos inválidos");
        }
    }
}
