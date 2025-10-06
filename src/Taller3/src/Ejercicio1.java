import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double suma = 0;
        int contador = 0;
        double nota = 0;
        double promedio = 0;
        while (nota != -1) {
            suma = suma + nota;
            contador++;
            System.out.println("Ingrese su nota (o -1 para terminar y mostrar el promedio): ");
            nota = sc.nextDouble();
        }
        if ( contador > 0) {
            promedio = suma / contador;
            System.out.println("Promedio: " + promedio);
        } else  {
            System.out.println("No existe su nota");
        }
    }
}

