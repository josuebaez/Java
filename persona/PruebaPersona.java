package persona;

public class PruebaPersona{
    public static void main(String[] args){
        Persona persona1 = new Persona("Josue", "Baez");
        System.out.println(persona1); 
        Persona persona2 = new Persona("Maria", "Gonzalez");
        System.out.println(persona2);

        System.out.println("Numero de personas: "+ Persona.getPersonas());
    }
}