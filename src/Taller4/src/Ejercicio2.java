import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ciclo;
        int horas;
        double costoHoras = 0;
        double total = 0;
        System.out.println("ingrese el tipo de ciclo (rapido/normal): ");
        ciclo = sc.nextLine();
        System.out.println(" ingrese las horas de uso");
        horas = sc.nextInt();

        if (horas > 0 && horas <= 5) {
            if (ciclo.equals("rapido")) {
                costoHoras = 2.0;
            } else if (ciclo.equals("normal")) {
                costoHoras = 1.5;
            } else {
                costoHoras = 0.0;
                System.out.println("ciclo invalido");
            }
            if (costoHoras > 0) {
                int i = 1;
                while (i <= horas) {
                    total = total + costoHoras;
                    i = i + 1;
                }
                System.out.println("costo total: " + total);

            } else {
                System.out.println("horas invalidas");
            }

        }
    }
}
