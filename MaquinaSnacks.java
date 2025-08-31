package maquina_snacks;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MaquinaSnacks {

    public static void main(String[] args) {
        maquinaSnacks();
    }

    private static void maquinaSnacks() {
        var salir = false;
        var consola = new Scanner(System.in);

        List<Snack> productos = new ArrayList<>();
        System.out.println("******* mostrar Snacks *******");
        Snacks.mostrarSnacks();

        while (!salir){
            try {
                var opcion = mostraMenu(consola);
                salir = ejecutarOpciones(opcion,consola,productos);

            }catch (Exception e){
                System.out.println("Ocurrio unerror" + e.getMessage());
            }
            finally {
                System.out.println( );
            }
        }

    }

    public static int mostraMenu(Scanner c){
        System.out.println("""
                Menu:
                1. comprar snack
                2. mostrar ticket
                3. agregar nuevo snack
                4. salir
                elige una opcion: \s""");

        return Integer.parseInt(c.nextLine());
    }

    private static  boolean ejecutarOpciones(int opcion, Scanner consola, List<Snack> productos) {
        var salir = false;
         switch (opcion){
             case 1 -> comprarSnack(consola,productos);
             case 2 -> mostrarTicket(productos);
             case 3 -> agragarSnack(consola);
             case 4 -> {
                 System.out.println("salio con EXITO");
                 salir = true;
             }
             default -> System.out.println("opcion invalida");
         }
        return salir;
    }

    private static void comprarSnack(Scanner c, List<Snack> productos){
        System.out.println("que snack quieres comprar id?: ");
        var idSnack = Integer.parseInt(c.nextLine());
        var snackEncontrado = false;

        for (var snack: Snacks.getsnacks()){
            if (snack.getIdSnack()== idSnack){
                productos.add(snack);
                snackEncontrado = true;
                System.out.println("ok snack agragado: " + snack);
                break;
            }
        }
        if (!snackEncontrado){
            System.out.println("snack no encotrado: "+ idSnack);
        }
    }

    private static void mostrarTicket(List<Snack> productos){
        double total = 0;
        System.out.println("*** tu compra es: ***");
        for (var snack: productos){
            System.out.println(snack);
            total += snack.getPrecio();
        }

        System.out.println("**TOTAL = $"+ total+" **");
    }

    private static void agragarSnack(Scanner consola){
        System.out.println("Nombre del Snack: " );
        var nombre = consola.nextLine();
        System.out.println("precio del snack: ");
        var precio =  Double.parseDouble(consola.nextLine());
        Snacks.agregarSnack(new Snack(nombre,precio));
        System.out.println("tu snack se agrego correctamente: ");
        Snacks.mostrarSnacks();
    }

}
