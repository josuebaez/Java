import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Listas {
    public static void main(String[] args) {
        List<String> miLista = new ArrayList<>();
        miLista.add("Lunes");
        miLista.add("Martes");
        miLista.add("Miercoles");
        miLista.add("Jueves");
        miLista.add("Viernes");
        miLista.add("Sabado");
        miLista.add("Domingo");

        // for(String elemento: miLista ){
        //      System.out.println("Dia de la semana" + elemento);
        // }

        //Funcion Lambda para recorrer la lista
        // miLista.forEach(elemento -> {
        //     System.out.println("Dia de la semana: " + elemento);
        // });

        //miLista.forEach(System.out::println); //Metodo de referencia, donde con System.out::println se imprime cada elemento de la lista

        //Otra forma de crear una lista con Arrays.asList que es para crear listas de manera rapida
        List<String> nombres = Arrays.asList("Juan","Pedro","Simon","Mateo");
        nombres.forEach(System.out::println);
    }
}
