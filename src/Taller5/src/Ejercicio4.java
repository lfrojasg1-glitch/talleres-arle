import java.util.Scanner;

public class Ejercicio4 {
    public static String clasificarPersonas (int edad){
        if (edad >= 0 && edad <= 12) {
            return "Niño";
        }else if (edad >= 13 && edad <= 17) {
            return "Adolescente";
        } else if (edad >= 18 && edad <= 59) {
            return "Adulto";
        } else if (edad >= 60) {
            return "Adulto mayor";
        } else {
            return "Edad invalida";
        }
    }
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int edad;
        String resultado;
        System.out.println("ingrese la edad: ");
        edad = leer.nextInt();
        resultado = clasificarPersonas (edad);
        System.out.println(resultado);

    }
}