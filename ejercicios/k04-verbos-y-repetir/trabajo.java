import java.util.ArrayList;
import java.util.List;

public class Inventario {

    static final int MAX_STOCK = 100;
    static final int MIN_STOCK = 5;

    private int cantidad;
    private List<String> productos = new ArrayList<>();

    public Inventario(int cantidad) {
        this.cantidad = cantidad;
    }

    public void sumar(int n) {
        cantidad = cantidad + n;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void cargar() {
        productos.add("manzana");
        productos.add("pera");
        productos.add("banana");
        productos.add("naranja");
        productos.add("uva");
        productos.add("kiwi");
    }
}
