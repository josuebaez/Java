package maquina_snacks;
import java.util.ArrayList;
import java.util.List;

public class Snacks {
    private static final List<Snack> snacks;
    
    //Bloque de inicialización estático para inicializar la lista de snacks
    static{
        snacks = new ArrayList<>();
        snacks.add(new Snack("Papas", 25.5));
        snacks.add(new Snack("Refresco", 30));
        snacks.add(new Snack("Sandwich", 45));
    }

    public static void agregarSnack(Snack snack){
        snacks.add(snack);
    }

    public static void mostrarSnacks(){
        var inventario = "";
        for(Snack snack : snacks){
            inventario += snack.toString() + "\n";
       }
       System.out.println("Inventario");
       System.out.println(inventario);
    }

    public static List<Snack> getSnacks(){
        return snacks;
    }
}
