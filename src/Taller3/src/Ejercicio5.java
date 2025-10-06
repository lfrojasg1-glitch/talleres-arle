import java.util.Scanner;
public class Ejercicio5 {
    public static void main(String[] args) {
        int a = 0;
        int e = 0;
        int i = 0;
        int o = 0;
        int u = 0;
        String palabra;
        System.out.println("Ingrese una palabra");
        Scanner sc = new Scanner(System.in);
        palabra = sc.nextLine();
        palabra = palabra.toLowerCase();
        for (int j = 0; i < palabra.length(); j++) {
            char letra = palabra.charAt(j);
            if (letra == 'a') {
                a = a + 1;
            } else if (letra == 'e') {
                e = e + 1;
            }  else if (letra == 'i') {
                i = i + 1;
            } else if ( letra == 'o') {
                o = o + 1;
            } else if ( letra == 'u') {
                u = u + 1;
            }
            System.out.println("Las vocales que tiene esta palabra son");
            System.out.println("a = " + a);
            System.out.println("e = " + e);
            System.out.println("i = " + i);
            System.out.println("o = " + o);
            System.out.println("u = " + u);
            System.out.println("palabra = " + palabra);
        }

    }
}


