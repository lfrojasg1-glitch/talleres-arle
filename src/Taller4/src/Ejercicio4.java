import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numeroSecreto = 7;
        int numeroIntento;
        boolean acertado = false;

        while (!acertado) {
            System.out.println("adivine el numero (1-10): ");
            numeroIntento = sc.nextInt();
            if (numeroIntento == numeroSecreto){
                System.out.println("numero correcto");
                acertado = true;
            } else if (numeroIntento < numeroSecreto) {
                System.out.println("frio frio");
            } else {
                System.out.println("hirviendo de las neuronas que quemas y no le pegas");
            }
        }
    }
}
