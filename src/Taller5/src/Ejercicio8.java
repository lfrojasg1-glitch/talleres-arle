import java.util.Scanner;

public class Ejercicio8 {
    public static String encontrarMayorMenor() {
        Scanner sc = new Scanner(System.in);
        boolean primerNumero = true;
        int mayor = 0;
        int menor = 0;
        int numero;
        String resultado = "";
        do {
            System.out.print("Ingrese un número (0 para terminar): ");
            numero = sc.nextInt();
            if (numero != 0) {
                if (primerNumero == true) {
                    mayor = numero;
                    menor = numero;
                    primerNumero = false;
                } else {
                    if (numero > mayor) {
                        mayor = numero;
                    }
                    if (numero < menor) {
                        menor = numero;
                    }
                }
            }
        } while (numero != 0);

        if (primerNumero == false) {
            resultado = "El número mayor es: " + mayor + "\n" +
                    "El número menor es: " + menor;
        } else {
            resultado = "No se ingresaron números.";
        }
        return resultado;
    }

    public static void main(String[] args) {
        String salida = encontrarMayorMenor();
        System.out.println(salida);
    }
}
