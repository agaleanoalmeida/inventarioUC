
package inventario;

public class Ropa extends Producto implements Impuesto {
    
public Ropa(String nombre, double precio, int stock) {
    super(nombre, precio, stock);
}

@Override
public double calcularImpuesto() {
    return precio * 0.08; // 8% impuesto
}

@Override
public double calcularPrecioFinal() {
    return precio + calcularImpuesto();
}

}