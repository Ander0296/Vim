public class Producto implements Vendible {
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public boolean hayStock() {
        return stock > 0;
    }

    public void vender() {
        if (hayStock()) {
            stock = stock - 1;
        }
    }

    public double precioFinal() {
        return precio;
    }

    public String etiqueta() {
        return nombre + " $" + precioFinal();
    }
}
