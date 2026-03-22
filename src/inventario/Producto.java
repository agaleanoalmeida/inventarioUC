
package inventario;

//Clase abstracta de producto
public abstract class Producto {
    
    protected String nombre;
    protected double precio;
    protected int stock;

//Constructor
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    
// Método abstracto (polimorfismo)
public abstract double calcularPrecioFinal();

// Método común
public void mostrarInfo() {
    System.out.println("Nombre: " + nombre);
    System.out.println("Precio base: " + precio);
    System.out.println("Stock: " + stock);
}

}



