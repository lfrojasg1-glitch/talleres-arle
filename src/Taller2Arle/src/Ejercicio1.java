import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String tamañoCafe;
        int precio;

        System.out.println("Ingrese el tamaño del cafe");
        tamañoCafe = scanner.nextLine();
        switch (tamañoCafe){
            case "Pequeño": {
                precio = 5000;
                System.out.println( " el precio del cafe es " + precio);
                break;

            }
            case "mediano" : {
                precio = 7000;
                System.out.println( "el precio del cafe es " + precio);
                break;

            } case "grande": {
                precio = 10000;
                System.out.println(" el precio del cafe es " + precio);
                break;
            }
            default: {
                System.out.println("ninguna opción es valida ");
                break;
            }

        }

    }
}