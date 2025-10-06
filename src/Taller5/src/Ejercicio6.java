import java.util.Scanner;

public class Ejercicio6 {
    public static String calcularPromedio(double calificacionValida) {
        Scanner sc = new Scanner(System.in);

        double suma = 0;
        double contador = 0;
        double promedio = 0;
        double calificacionInvalida = 0;

        do {
            System.out.println("Ingrese calificacion entre 0 a 10 (o -1 para terminar): ");
            calificacionValida = sc.nextDouble();

            if (calificacionValida != -1) {
                if (calificacionValida >= 0 && calificacionValida <= 10) {
                    suma = suma + calificacionValida;
                    contador++;
                } else {
                    calificacionInvalida++;
                    System.out.println("Calificacion invalida, debe ser entre 0-10");
                }
            }
        } while (calificacionValida != -1);

        if (contador > 0) {
            promedio = suma / contador;
            System.out.println("Promedio: " + promedio);
            System.out.println("Calificaciones validas: " + contador);
            System.out.println("Calificaciones invalidas: " + calificacionInvalida);
        } else {
            System.out.println("No se ingresaron calificaciones validas");
        }

        return "Proceso terminado";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double calificacionValida;
        System.out.println("Ingrese calificacion entre 0 a 10: ");
        calificacionValida = sc.nextDouble();

        double suma;
        double contador;
        double promedio;
        double calificacionInvalida;

        calcularPromedio(calificacionValida);
    }
}


