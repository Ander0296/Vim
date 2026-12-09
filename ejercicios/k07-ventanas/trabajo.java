package tienda;

/**
 * Ticket de compra.
 */
public class Ticket {

    public void imprimir() {
        System.out.println(formatear("pera", 0.00));
        System.out.println(formatear("queso", 0.00));
        System.out.println(formatear("zapallo", 0.00));
        System.out.println(formatear("facturas", 0.00));
    }

    // TODO: acá va el método formatear de Precios.java
}
