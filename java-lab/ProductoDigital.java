public class ProductoDigital extends Producto {
    private double descuento;

    public ProductoDigital(String nombre, double precio, double descuento) {
        super(nombre, precio, 999);
        this.descuento = descuento;
    }

    public double precioFinal() {
        return getPrecio() - getPrecio() * descuento / 100;
    }

    public String etiqueta() {
        return "[digital] " + super.etiqueta();
    }
}
