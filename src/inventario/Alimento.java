package inventario;


public class Alimento extends Producto{

    public Alimento(String nombre, double precio, int stock) 
    { super(nombre, precio, stock);}
    
  @Override
public double calcularPrecioFinal() {
    return precio;
}
    

}
