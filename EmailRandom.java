import java.util.Scanner;
import java.util.Random;

public class EmailRandom {
    
    public static void main(String[] args) {
        generadoEmail();
    }

    static void generadoEmail() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese su nombre o primer nombre: ");
        String nombre = scanner.nextLine().toLowerCase();

        System.out.print("Ingrese su primer apellido: ");
        String apellido = scanner.nextLine().toLowerCase();
        
        String[] dominios = {
            "@gmail.com", "@yahoo.com", "@hotmail.com", "@outlook.com", "@icloud.com", "@ipn.mx", "@patitos.com"
        };
        
        Random random = new Random();
        int indiceDominio = random.nextInt(dominios.length);
        
        String dominioAleatorio = dominios[indiceDominio];

        String email = nombre + "." + apellido + dominioAleatorio;
        
        System.out.println("Su corre generado es: " + email);
    }
}

