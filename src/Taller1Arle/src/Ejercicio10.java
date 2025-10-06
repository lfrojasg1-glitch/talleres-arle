import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Color del semáforo (rojo/amarillo/verde): ");
        String color = sc.nextLine();
        if (color.equals("rojo")) {
            System.out.println("detente.");
        } else if (color.equals("amarillo")) {
            System.out.println("precaución.");
        } else if (color.equals("verde")) {
            System.out.println("avanza.");
        } else {
            System.out.println("Color no reconocido.");
        }
    }
}

