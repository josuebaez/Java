package maquina_snacks;
import java.io.Serializable;
import java.util.Objects;

public class Snack implements Serializable{
    private static int contadorSnacks = 0;
    private int idSnack;
    private String nombre;
    private double precio;

    public Snack(){
        this.idSnack = ++contadorSnacks;
    }

    public Snack(String nombre , double precio){
        this(); // Llama al constructor sin argumentos para inicializar idSnack
        this.nombre = nombre;
        this.precio = precio;
    }

    public static int getContadorSnacks(){
        return contadorSnacks;
    }
    //Para que el contadorSnacks no se modifique desde fuera de la clase, no se crea el método set
    // public static void setContadorSnacks(int contadorSnacks){ 
    //     Snack.contadorSnacks = contadorSnacks;
    // }

    public int getIdSnack(){
        return idSnack;
    }
    //Igual que con el contadorSnacks, no se crea el método set para que no se modifique el idSnack 
    // public void setIdSnack(int idSnack){
    //     this.idSnack = idSnack;
    // }

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public double getPrecio(){
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override   
    public String toString(){
        return "Snack [idSnack=" + idSnack + ", nombre=" + nombre + ", precio=" + precio + "]";
    }

    @Override
    //Metodo equals para comparar dos objetos Snack por su idSnack
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false; // Comprueba que el objeto no es nulo y que es de la misma clase
        Snack snack = (Snack) o; // Hace un casting del objeto a Snack
        return idSnack == snack.idSnack && Double.compare(precio, snack.precio) == 0 && Objects.equals(nombre, snack.nombre); // Compara los atributos del objeto
    }

    @Override
    //Metodo hashCode para generar un código hash basado en los atributos del objeto
    public int hashCode(){
        return Objects.hash(idSnack, nombre, precio); // Genera un código hash basado en los atributos del objeto
    }
}
