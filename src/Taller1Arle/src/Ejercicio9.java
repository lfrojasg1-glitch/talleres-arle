import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean tieneLicencia;
        boolean estaVigente;
        boolean cumpleCategoria;
        System.out.print("¿Tiene licencia? (true/false): ");
        tieneLicencia = sc.nextBoolean();
        System.out.print("¿Está vigente? (true/false): ");
        estaVigente = sc.nextBoolean();
        System.out.print("¿Cumple categoría? (true/false): ");
        cumpleCategoria = sc.nextBoolean();
        if (!tieneLicencia) {
            System.out.println("No puede aplicar");
        } else if (!estaVigente) {
            System.out.println("No puede aplicar");
        } else if (!cumpleCategoria) {
            System.out.println("No puede aplicar");
        } else {
            System.out.println("Puede aplicar a la vacante");
        }
    }
}