import java.util.Scanner;
public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ciclos;

        System.out.println("Ingrese número de ciclos: ");
        ciclos = sc.nextInt();

        if (ciclos > 0) {
            for (int i = 1; i <= ciclos; i++) {
                System.out.println("Ciclo " + i + ": Rojo");
                System.out.println("Ciclo " + i + ": Amarillo");
                System.out.println("Ciclo " + i + ": Verde");

                if (i % 2 == 0) {
                    System.out.println("Pausa extra en verde");
                }
            }
        } else {
            System.out.println("Ciclos inválidos");
        }
    }
}
