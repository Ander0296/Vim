package tienda;

/**
 * Inventario de la tienda.
 */
public class Inventario {

    public static final int CODIGO_PAN = 101;
    public static final int CODIGO_LECHE = 102;
    public static final int CODIGO_QUESO = 103;
    public static final int CODIGO_YOGUR = 104;
    public static final int CODIGO_HARINA = 105;
    public static final int CODIGO_ACEITE = 106;
    public static final int CODIGO_ARROZ = 107;
    public static final int CODIGO_TOMATE = 108;

    public void imprimirLargo() {
        System.out.println("pan: 12 unidades, minimo 5 unidades");
        System.out.println("leche: 30 unidades, minimo 5 unidades");
        System.out.println("queso: 8 unidades, minimo 5 unidades");
        System.out.println("yogur: 24 unidades, minimo 5 unidades");
        System.out.println("harina: 15 unidades, minimo 5 unidades");
        System.out.println("aceite: 9 unidades, minimo 5 unidades");
        System.out.println("arroz: 40 unidades, minimo 5 unidades");
        System.out.println("tomate: 55 unidades, minimo 5 unidades");
    }

    public void imprimirCorto() {
        System.out.println("pan: 12 unid.");
        System.out.println("leche: 30 unid.");
        System.out.println("queso: 8 unid.");
    }

    // public void imprimirViejo() {
    // System.out.println("Inventario");
    // System.out.println("----------");
    // System.out.println("sin datos");
    // }
}
