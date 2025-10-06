import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String claveCorrecta;
        claveCorrecta = "Azrael123";
        String claveIngresada;
        System.out.println("ingresa la contraseña");
        claveIngresada = scanner.nextLine();
        if (claveIngresada.equals(claveCorrecta)) {
            System.out.println("Aceeso concedido master");
        } else {
            System.out.println("no entras por hacker");
        }
    }
}