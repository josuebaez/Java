package ventas;

public class Orden {
    private final int idOrden;
    private Producto[] productos;
    private int contadorProductos;
    private static final int MAX_PRODUCTOS =  10;
    private static int contadorOrdenes;

    public Orden(){
        this.idOrden = ++Orden.contadorOrdenes;
        this.productos  = new Producto[Orden.MAX_PRODUCTOS];
    }

    public void agregarProducto(Producto producto){
        if(this.contadorProductos < Orden.MAX_PRODUCTOS){
            this.productos[this.contadorProductos++] = producto;
        }
        else{
            System.out.println("Has superado el numero de productos"+ Orden.MAX_PRODUCTOS);
        }
    }

    public double totalVentas(){
        double total = 0;

        for(int i =0; i<this.contadorProductos; i++){
            var producto = this.productos[i];
            total += producto.getPrecio();
        }
        return total;
    }

    public void mostrarProductos(){
        System.out.println("ID Orden: "+ this.idOrden);
        double totalProductos = this.totalVentas();
        System.out.println("\tEl total de la venta es: $"+ totalProductos);
        System.out.println("\tProductos: ");
        for(int i=0; i<this.contadorProductos; i++){
            System.out.println("\t\t" + this.productos[i]);
        }
    }
    
}
