import java.util.Scanner;

public class Cajero
{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
	    System.out.println("******Ceajero Automatico******");
	    double saldo = 1000;
	    int opcion = 0;
        
        while(opcion !=4){
            System.out.println("1.Depositar dinero");
            System.out.println("2.Retirar dinero");
            System.out.println("3.Consultar saldo");
            System.out.println("4.Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();
            
            switch(opcion){
                
                case 1:
                    System.out.print("Ingrese la cantidad que desa depositar $");
                    double deposito = scanner.nextDouble();
                    saldo += deposito;
                    System.out.println("Deposito realizado con exito");
                    System.out.println("Saldo actual $"+ saldo);
                    System.out.println();
                    break;
                    
                    case 2:
                    System.out.print("Ingrese la cantidad a retirar $");
                    double retiro = scanner.nextDouble();
                    if(retiro <= saldo){
                        saldo -= retiro;;
                        System.out.println("Retiro realizado con exito");
                        System.out.println();
                        System.out.println("Saldo actual $"+ saldo);
                        System.out.println();
                    }
                    else{
                        System.out.println("Saldo insuciente");
                        System.out.println();
                    }
                    break;
                    
                    case 3:
                    System.out.println("Consultando saldo...");
                    System.out.println();
                    System.out.println("Su saldo es de $"+ saldo);
                    System.out.println();
                    break;
                    
                    case 4:
                    System.out.println("Gracias por su preferencia");
                    break;
                    
                    default:
                    System.out.println("Opcion invalida");
            }
            
        }	    
	   
	  
	}
}
