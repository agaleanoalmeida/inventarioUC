package inventario;

public class Inventario {


    public static void main(String[] args) {
  
        // Polimorfismo: lista de tipo Producto
    Producto[] productos = new Producto[3];

    productos[0] = new Electronico("Laptop", 10000, 5);
    productos[1] = new Alimento("Manzana", 20, 50);
    productos[2] = new Ropa("Playera", 200, 30);

    // Recorrer productos
    for (Producto p : productos) {
        p.mostrarInfo();

        // Polimorfismo en acción
        System.out.println("Precio final: " + p.calcularPrecioFinal());

        System.out.println("----------------------");
    }
}

}