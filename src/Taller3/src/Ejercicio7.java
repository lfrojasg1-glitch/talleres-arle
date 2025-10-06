import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        int objetivo;
        int ahorroDiario;
        System.out.println("Ingrese el valor de objetivo: ");
        Scanner sc = new Scanner(System.in);
        objetivo = sc.nextInt();
        System.out.println("Ingrese el valor del ahorro del dia");
        ahorroDiario = sc.nextInt();
        int dia = 0;
        int total = 0;
        while (total < objetivo) {
            total = total + ahorroDiario;
            dia = dia + 1;
        }
        System.out.println("se necesitan " + dia + " dias");

    }
}


