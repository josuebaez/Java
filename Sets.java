import java.util.Set;
import java.util.TreeSet;

public class Sets {
    public static void main(String[] args) {
        //Metodo Set no permite elementos duplicados
        //Metodo TreeSet ordena los elementos de forma natural, considerando su valor Unicode
        Set<String> conjunto = new TreeSet<>(); 
        conjunto.add("Simon");
        conjunto.add("Simon");
        conjunto.add("Pedro");
        conjunto.add("Mateo");
        conjunto.add("Andres");
        
        conjunto.forEach(System.out::println);

        conjunto.remove("Pedro");
        System.out.println("-------");
        conjunto.forEach(System.out::println);
    }
}
