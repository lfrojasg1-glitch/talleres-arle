import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String prioridad;
        System.out.println("ingrese prioridad ");
        prioridad = scanner.nextLine();
        switch (prioridad) {
            case "vip": {
                System.out.println("ya mismo te soluciono bb ");
                break;
            }
            case "menos importante": {
                System.out.println(" en 1 hora resolvemos ");
                break;
            }
            case "mejor mierda": {
                System.out.println(" resuelve tu ");
                break;
            }
            default: {
                System.out.println("prioridad no reconocida");
            }
        }
    }
}