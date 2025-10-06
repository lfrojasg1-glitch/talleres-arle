import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int puntos = 0;
        String respuesta;

        for (int i = 1; i <= 3; i++) {
            if (i == 1) {
                System.out.println("Pregunta 1: ¿Capital de Francia?");
            } else if (i == 2) {
                System.out.println("Pregunta 2: ¿2+2?");
            } else {
                System.out.println("Pregunta 3: ¿Color del cielo?");
            }

            respuesta = sc.nextLine();

            if (i == 1 && respuesta.equals("paris")) {
                puntos = puntos + 1;
            } else if (i == 2 && respuesta.equals("4")) {
                puntos = puntos + 1;
            } else if (i == 3 && respuesta.equals("azul")) {
                puntos = puntos + 1;
            } else {
                System.out.println("Incorrecto");
            }
        }

        System.out.println("Puntos totales: " + puntos);
    }
}
