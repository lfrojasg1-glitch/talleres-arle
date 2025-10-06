import java.util.Scanner;
public class Ejercicio8 {
    public static void main(String[] args) {
        int capitalInicial;
        int interesesMensual;
        int meses;
        int saldo;
        System.out.println("ingresa la cantidad de meses");
        Scanner sc = new Scanner(System.in);
        meses = sc.nextInt();
        System.out.println("cuanto dinero vas a meter");
        capitalInicial = sc.nextInt();
        System.out.println("ingresa la cantidad de intereses mensual en un numero entero");
        interesesMensual = sc.nextInt();
        saldo = capitalInicial;
        for (int i = 1; i <= meses; i++) {
            saldo = saldo + saldo * interesesMensual / 100;
        }
        System.out.println("saldo final: " + saldo);
    }
}

