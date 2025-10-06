import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad;
        edad = 23;
        boolean aproboExamen;
        aproboExamen = true;
        System.out.println( "ingrese edad");
        edad = sc.nextInt();
        System.out.println( " ¿aprobo examen teorico? (true/false) ");
        aproboExamen = sc.nextBoolean();
        if ( edad >= 16 && aproboExamen ) {
            System.out.println( " licencia habilitada");
        } else {
            System.out.println( "no cumple los requisitos" );
        }
    }
}