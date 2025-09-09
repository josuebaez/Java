package animales;

public class Animal {
   public void hacerSonido(){
        System.out.println("El animal hace un sonido");
   }
}

//Herencia
class Perro extends Animal {
    @Override
    public void  hacerSonido(){
        System.out.println("El perro hace wauf");
    }
    /*@Override //Anotación que indica que se está sobreescribiendo un método de la clase padre
    public void dormir(){
        System.out.println("El perro duerme 10 horas");//Sobreescritura de métodos
        super.dormir(); //Llamada al método de la clase padre
    }*/
}
//Clase para Polimofismo
class Gato extends Animal{
    @Override
    public void hacerSonido(){
        System.out.println("El gato hace miau");
    }
}

class PruebaAnimal{
    public static void main(String[] args) {
        System.out.println("---Polimorfismo---");     

        Animal animal = new Perro(); //Polimorfismo: una referencia de tipo Animal que apunta a un objeto de tipo Perro
        animal.hacerSonido();
    }
}
