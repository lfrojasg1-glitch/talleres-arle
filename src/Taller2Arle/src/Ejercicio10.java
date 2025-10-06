import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cargo;
        double bonificacion;
        int salarioBase;
        double total;
        System.out.println("Ingrese su cargo (junior/senior/medio): ");
        cargo = sc.nextLine();
        switch (cargo) {
            case "junior":
                System.out.println("Ingrese su salario");
                salarioBase = sc.nextInt();
                double bonificacionJr = salarioBase * (0.05);
                total = bonificacionJr;
                System.out.println("bonificacion: " + total);
                break;
            case "senior":
                System.out.println("Ingrese su salario");
                salarioBase = sc.nextInt();
                double bonificacionSenior = salarioBase * (0.10);
                total = bonificacionSenior;
                System.out.println("bonificacion: " + total);
                break;
            case "medio":
                System.out.println("Ingrese su salario");
                salarioBase = sc.nextInt();
                double bonificacionMedio = salarioBase * (0.20);
                total = bonificacionMedio;
                System.out.println("bonificacion: " + total);
                break;
            default:
                System.out.println("cargo no valido");
        }

    }
}
