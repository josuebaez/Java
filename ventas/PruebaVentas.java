package ventas;
import java.util.Scanner;

public class PruebaVentas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Orden orden = new Orden();
        int opcion = 0;

        do{
            System.out.println("******Sistema de ventas******");
            System.out.println("1.Añadir producto");
            System.out.println("2.Mostrar productos");
            System.out.println("3.Salir");
            System.out.print("Elija una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            switch(opcion){
                case 1:
                System.out.print("Ingrese el tipo de producto: ");
                String nombre = scanner.nextLine();
                System.out.print("Ingrese el precio del producto: $");
                double precio = scanner.nextDouble();
                scanner.nextLine(); // Limpiar el buffer
                Producto producto = new Producto(nombre, precio);
                orden.agregarProducto(producto);
                break;

                case 2:
                orden.mostrarProductos();
                break;

                case 3:
                System.out.println("Saliendo del sistema de ventas...");
                break;

                default:
                System.out.println("Opcion invalida, elija otra opcion: ");
            }

        }while(opcion !=3);

        scanner.close();
    }

    //Forma para mosrtrar los productos sin el menu y mostrar el ID de Orden
    // var camisa = new Producto("Camisa", 50);
    // System.out.println(camisa);
    // var pantalon = new Producto("Pantalon", 100);
    // System.out.println(pantalon);
    // var zapato = new Producto("Zapato", 150);
    // system.out.println(zapato);

    // var orden1 = new Orden();
    // orden1.agregarProducto(camisa);
    // orden1.agregarProducto(pantalon);
    // orden1.agregarProducto(zapato);
    // orden1.mostrarProductos();
}
