import java.util.HashMap;
import java.util.Map;

public class Mapa {
    public static void main(String[] args) {
        // Crear un mapa para almacenar pares clave-valor, no se permiten claves duplicadas
        Map<String, String> personas = new HashMap<>();
        personas.put("nombre", "Juan"); //Metodo put para agregar elementos al mapa
        personas.put("apellido", "Perez");
        personas.put("edad", "25");

        System.out.println("Valores del mapa: ");
        personas.entrySet().forEach(System.out::println);//Metodo entrySet para obtener los pares clave-valor

        personas.put("edad", "27"); // Sobrescribe el valor asociado a la clave "edad"

        personas.remove("apellido"); // Elimina el par clave-valor con la clave "apellido"
        System.out.println("\nMapa despues de modificar la edad: ");
        personas.entrySet().forEach(System.out::println);


        //Ierar sobre las claves del mapa
        System.out.println("\nIterando sobre las claves del mapa: ");
        personas.forEach((key, value)->{
            System.out.println("Clave: " + key + ", Valor: " + value);
        });
    }
}
