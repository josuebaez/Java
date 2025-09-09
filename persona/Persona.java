//Se eejcuta en terminal Unix
//Debe de estar fuera de la carpeta y ejecutar por ejemplo: 
//javac persona(carpeta la que se accedera)/Persona.java/PruebaPersona.java 
//para poder compilar ambos y luego ejecutar en el que se encuentre la obtencion de datos

package persona;

public class Persona
{
    private static int Personas = 0;//Atributo de clase o estatico
    private int idUnico;
    private String nombre;
    private String apellido;
    
    public Persona(String nombre, String apellido){
        this.nombre = nombre;
        this.apellido = apellido;

        //Persona.personas++;
        this.idUnico = ++Persona.Personas;
    }
     
    @Override
    public String toString(){//Metodo que devuelve una cadena de texto
        return "ID: " + this.idUnico + " " + this.nombre + " " + " " + this.apellido;
    }

    // public void mostrarPersona(){
    //     System.out.println("Su nombre es: "+ this.nombre);
    //     System.out.println("Su apellido es: "+ this.apellido);
    // }
    
    public String getNombre(){
        return this.nombre;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public String getApellido(){
        return this.apellido;
    }
    
    public void setApellido(String apellido){
        this.apellido = apellido;        
    }

    public static int getPersonas(){
        return Persona.Personas;
    }
}