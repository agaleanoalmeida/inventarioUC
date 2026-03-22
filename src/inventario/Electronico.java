
package inventario;


public class Electronico extends Producto implements Impuesto {
    
    public Electronico(String nombre, double precio, int stock) {
        super(nombre, precio, stock);
    }
    
    @Override public double calcularImpuesto() { return precio * 0.15;
    } // 15% impuesto } @Override public double calcularPrecioFinal() { return precio + calcularImpuesto(); }

    @Override
    public double calcularPrecioFinal() {
        return precio + calcularImpuesto();
    }
}
