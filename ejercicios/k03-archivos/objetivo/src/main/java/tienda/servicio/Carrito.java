package tienda.servicio;

import java.util.ArrayList;

public class Carrito {
    private final ArrayList<String> items = new ArrayList<>();
    private double total;

    public void agregar(String item, double precio) {
        items.add(item);
        total = total + precio;
    }
}
