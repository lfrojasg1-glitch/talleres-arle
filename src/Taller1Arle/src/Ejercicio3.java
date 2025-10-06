public class Ejercicio3 {
    public static void main(String[] args) {
        int hora;
        hora = 12;
        System.out.println("ingrese la hora");
        if (hora >= 6 && hora < 12 ) {
            System.out.println(" gud mornin");
        } else if ( hora >= 12 && hora < 18 ){
            System.out.println( "a levantarse");
        } else if ( hora >= 18 && hora <= 23 || hora < 6 ) {
            System.out.println("a mimir ");
        } else {
            System.out.println(" hora no valida");
        }

    }
}