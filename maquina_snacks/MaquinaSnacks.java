package maquina_snacks;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class MaquinaSnacks {
    public static void main(String[] args) {
        maquinaSnacks();
    }

    public static void maquinaSnacks(){
        var salir = false;
        var consola = new Scanner(System.in);

        //Creacion de la lista snacks
        List<Snack> productos = new ArrayList<>();
        System.out.println("******** Bienvenido a la Maquina de Snacks ********");
        Snacks.mostrarSnacks();
        
        while(!salir){

            try {
                var opcion = mostrarMenu(consola);
                salir = ejecutarOpcion(opcion, consola, productos);
                
            } catch (Exception e) {
                System.out.println("Ups. Ocurrio un error: " + e.getMessage());
            }
            finally{
                System.out.println();
            }
        }
    }

    private static int mostrarMenu(Scanner consola){
        System.out.println("1.Comprar Snack");
        System.out.println("2.Mostrar Ticket");
        System.out.println("3.Agregar nuevo snack");
        System.out.println("4.Salir");
        System.out.print("Ingrese una opcion: ");
        return Integer.parseInt(consola.nextLine());
    }

    private static boolean ejecutarOpcion(int opcion, Scanner consola, List<Snack> productos){
        var salir = false;
        switch(opcion){
            case 1 -> comprarSnack(consola, productos);
            case 2 -> mostrarTicket(productos);
            case 3 -> agregarSnack(consola);
            case 4 -> {
                System.out.println("Gracias por su compra. Vuelva pronto!");
                salir = true;
            }
            default -> System.out.println("Opcion no valida");
        }
        return salir;
    }

    private static void comprarSnack(Scanner consola, List<Snack> productos){
        System.out.print("Que snack quieres comprar (ID) ? ");
        var idSnack = Integer.parseInt(consola.nextLine());
        var snackEncontrado = false;
        for(var snack : Snacks.getSnacks()){
            if(idSnack == snack.getIdSnack()){
                //Se agrega el snack encontrado 
                productos.add(snack);
                System.out.println("Snack agregado: "+ snack);;
                snackEncontrado = true;
                break;
            }
        }

        if(!snackEncontrado){
            System.out.println("No se encontro el snack con ID: " + idSnack);

        }
    }

    private static void mostrarTicket(List<Snack> productos){
        var ticket = "***Ticket de compra***\n";
        var total = 0.0;
        for(var producto : productos){
            ticket += "\n\t- " + producto.getNombre() + " - $" + producto.getPrecio();
            total += producto.getPrecio();     
        }
        ticket += "\n\tTotal -> $" + total;
        System.out.println(ticket);
    }

    public static void agregarSnack(Scanner consola){
        System.out.print("Nombre del snack: ");
        var nombre = consola.nextLine();
        System.out.print("Precio del snack: ");
        var precio = Double.parseDouble(consola.nextLine());
        Snacks.agregarSnack(new Snack(nombre, precio));
        System.out.println("Snack agregado...");
        Snacks.mostrarSnacks(); 
    }
}
