import java.util.Scanner;

public class Ejercicio3 {

    public static String tablaMultiplicar(int numero, int limite) {
        String tabla = "";
        for (int i = 1; i <= limite; i++) {
            int resultado = numero * i;
            tabla = tabla + (numero + " x " + i + " = " + resultado + "\n");
        }
        return tabla;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int limite;
        String resultado;
        System.out.println("Ingrese un numero: ");
        numero = sc.nextInt();
        System.out.println("Ingrese el limite: ");
        limite = sc.nextInt();
        resultado = tablaMultiplicar(numero, limite);
        System.out.println("\nLa tabla de multiplicar es:\n" + resultado);
    }
}