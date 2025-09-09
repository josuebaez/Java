import java.util.Scanner;
import java.util.Random;

public class ID {
    public static void main(String[] args) {
        generadoID();
    }

    static void generadoID() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese su nombre o primer nombre: ");
        String nombre = scanner.nextLine().substring(0, 2).toUpperCase();

        System.out.print("Ingrese su primer apellido: ");
        String apellido = scanner.nextLine().substring(0, 2).toUpperCase();

        System.out.print("Ingrese su año de nacimiento: ");
        int nacimiento = scanner.nextInt();
        String nacimientoStr = String.valueOf(nacimiento); // Convertir a String
        String anioNacimiento = nacimientoStr.substring(2); // Obtener los últimos dos dígitos

        Random aleatorio = new Random();
        int numeroAleatorio = 1000 + aleatorio.nextInt(9000); // Generar un número entre 1000 y 9999

        String idUnico = nombre + apellido + anioNacimiento + String.format("%04d", numeroAleatorio);

        System.out.println("El ID único generado es: " + idUnico);
    }
}

