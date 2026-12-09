package tienda;

/**
 * Ticket de compra.
 */
public class Ticket {

    public void imprimir() {
        System.out.println(formatear("pera", 1.45));
        System.out.println(formatear("queso", 6.80));
        System.out.println(formatear("zapallo", 1.35));
        System.out.println(formatear("facturas", 4.25));
    }

    public static String formatear(String nombre, double precio) {
        String linea = String.format("%-10s $%6.2f", nombre, precio);
        return linea.toUpperCase();
    }
}
