import java.util.Scanner;
    public class ejercicio3{
        public static void main(String[] args) {
            int numero;
            System.out.println("Ingrese un numero");
            Scanner sc = new Scanner(System.in);
            numero = sc.nextInt();
            System.out.println("tabla del " + numero);
            for (int i = 1; i <= 10; i++) {
                System.out.println(numero * i);
            }
        }
    }


