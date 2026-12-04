import java.util.ArrayList;
import java.util.List;

public class Inventario {

    static final int max_stock = 100;
    static final int min_stock = 5;

    private int cant;
    private List<String> productos = new ArrayList<>();

    public Inventario(int cant) {
        this.cant = cant;
    }

    public void sumar(int n) {
        cant = cant + n;
    }

    public int getCantidad() {
        return cant;
    }

    public void cargar() {
        String f1 = "manzana";
        String f2 = "pera";
        String f3 = "banana";
        String f4 = "naranja";
        String f5 = "uva";
        String f6 = "kiwi";
    }
}
