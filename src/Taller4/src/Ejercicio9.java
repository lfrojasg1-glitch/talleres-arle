import java.util.Scanner;
public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int actual, destino, i;

        System.out.println("Ingrese piso actual (1-5): ");
        actual = sc.nextInt();

        System.out.println("Ingrese piso destino (1-5): ");
        destino = sc.nextInt();

        if (actual >= 1 && actual <= 5 && destino >= 1 && destino <= 5) {
            if (actual < destino) {
                i = actual;
                while (i < destino) {
                    i = i + 1;
                    System.out.println("Subiendo a piso " + i);
                }
            } else if (actual > destino) {
                i = actual;
                while (i > destino) {
                    i = i - 1;
                    System.out.println("Bajando a piso " + i);
                }
            } else {
                System.out.println("Ya estás en el piso " + actual);
            }
        } else {
            System.out.println("Pisos inválidos");
        }
    }
}
