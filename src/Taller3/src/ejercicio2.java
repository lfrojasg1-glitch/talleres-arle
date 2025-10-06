import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        int par = 0;
        int impar = 0;

        int numeroIngresado;
        System.out.println("ingrese un número");
        Scanner sc = new Scanner(System.in);
        numeroIngresado = sc.nextInt();
        while (numeroIngresado != 0){
            if (numeroIngresado % 2 == 0){
                par = par + 1;
            }
            else {
                impar = impar + 1;
            }
            numeroIngresado = numeroIngresado -1;
        }
        System.out.println("par = " + par);
        System.out.println("impar = " + impar);
    }

}