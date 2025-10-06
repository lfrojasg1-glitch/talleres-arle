import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un numero (0 para terminar y mostrar el mayor y el menor): ");
        int numero = sc.nextInt();
        int numeroMayor = numero;
        int numeroMenor  = numero;
        while ( numero != 0 ) {
            if (numero > numeroMayor) {
                numeroMayor = numero;
            }
            if (numero < numeroMenor) {
                numeroMenor = numero;
            }
            System.out.println("ingrese un numero (0 para terminar): ");
            numero = sc.nextInt();
        }
        System.out.println("numeroMayor: " + numeroMayor);
        System.out.println("numeroMenor: " + numeroMenor);
    }
}