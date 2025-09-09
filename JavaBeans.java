import java.io.Serializable;
//Programa que utiliza JavaBeans para definir una clase Persona
//JavaBeans es una clase que debe cumplir con ciertas convenciones:
//1. Debe implementar la interfaz Serializable
//2. Debe tener un constructor sin argumentos
//3. Sus propiedades deben ser privadas
//4. Debe tener métodos get y set para acceder a las propiedades
public class JavaBeans {
    public static void main(String[] args) {
        Persona persona = new Persona();
        persona.setNombre("Juan");
        persona.setApellido("Lopez");
        //System.out.println("Persona = " + persona);
        System.out.println("Nombre: " + persona.getNombre() );
        System.out.println("Apellido: " + persona.getApellido());
    }
}

class Persona implements Serializable
{
    private String nombre;
    private String apellido;

    public Persona(){}

    public String getNombre(){
        return nombre;
    }

    public String getApellido(){
        return apellido;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setApellido(String apellido){
        this.apellido = apellido;
    }

    @Override
    public String toString(){
        return "Persona{ " + 
                "nombre= '" + nombre + '\'' + 
                ", apellido= " + apellido + '\'' +
                '}';
    }
}
