import java.util.Scanner;
import java.util.Random;

public class Email {
    
    public static void main(String[] args) {
        generadoEmail();
    }

    static void generadoEmail() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese su nombre o primer nombre: ");
        String nombre = scanner.nextLine().toLowerCase();

        System.out.print("Ingrese su primer apellido: ");
        String apellido = scanner.nextLine().toLowerCase();

        String email = nombre + "." + apellido + "@patito.com";
        
        System.out.println("Su corre generado es: " + email);
    }
}
