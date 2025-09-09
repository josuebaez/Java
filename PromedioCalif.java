import java.util.Scanner;

public class PromedioCalif
{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
	    System.out.println("******Registo de Calificaciones******");
	  
        System.out.print("Ingrese el numero de calificaciones que desea registrar ");
        int calificaciones = scanner.nextInt();
        int[] calif = new int[calificaciones];
        int suma = 0;

        
        for(int i=0; i<calificaciones; i++){
            System.out.print("Calificacion [" + i +"] = "); 
            calif[i] = scanner.nextInt();
            suma += calif[i];
        }
        
        double Promedio = (double)suma/calificaciones;
        System.out.printf("Tu promedio es de: %.2f\n", Promedio);
        
    }
	   
}