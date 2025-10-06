import java.util.Scanner;

public class Ejercicio9 {

    public static double areaCirculo(double radio) {
        double PI = 3.14159;
        return PI * radio * radio;
    }

    public static double areaRectangulo(double base, double altura) {
        return base * altura;
    }

    public static double areaTriangulo(double base, double altura) {
        return (base * altura) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion;
        double radio, base, altura, area;

        System.out.println("=== CALCULADORA DE AREAS ===");
        System.out.println("1. Área del circulo");
        System.out.println("2. Área del rectangulo");
        System.out.println("3. Área del triagulo");
        System.out.print("Seleccione una opcion: ");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.print("Ingrese el radio del círculo: ");
                radio = sc.nextDouble();
                area = areaCirculo(radio);
                System.out.println("El área del circulo es: " + area);
                break;
            case 2:
                System.out.print("Ingrese la base del rectángulo: ");
                base = sc.nextDouble();
                System.out.print("Ingrese la altura del rectángulo: ");
                altura = sc.nextDouble();
                area = areaRectangulo(base, altura);
                System.out.println("El área del rectángulo es: " + area);
                break;
            case 3:
                System.out.print("Ingrese la base del triangulo: ");
                base = sc.nextDouble();
                System.out.print("Ingrese la altura del triangulo: ");
                altura = sc.nextDouble();
                area = areaTriangulo(base, altura);
                System.out.println("El área del triangulo es: " + area);
                break;
            default:
                System.out.println("Opción invalida");
                break;
        }
    }
}
