import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int dia;
        System.out.println("ingrese un dia de la semana");
        dia = scanner.nextInt();
        switch (dia) {
            case 1, 2, 3, 4, 5: {
                System.out.println("hoy trabajas como esclavo de 8am a 8 pm");
                break;
            }
            case 6: {
                System.out.println("hoy trabajas de 10am a 2pm");
                break;
            }
            case 7: {
                System.out.println("descansas hoy");
                break;
            }
            default: {
                System.out.println("que piensas de la vida bro");
                break;
            }
        }
    }
}