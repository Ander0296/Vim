package tienda;

/**
 * Inventario de la tienda.
 */
public class Inventario {

    public static final int CODIGO_PAN = 100;
    public static final int CODIGO_LECHE = 100;
    public static final int CODIGO_QUESO = 100;
    public static final int CODIGO_YOGUR = 100;
    public static final int CODIGO_HARINA = 100;
    public static final int CODIGO_ACEITE = 100;
    public static final int CODIGO_ARROZ = 100;
    public static final int CODIGO_TOMATE = 100;

    public void imprimirLargo() {
        System.out.println("DEBUG paso por pan");
        System.out.println("pan: 12 unid., minimo 5 unid.");
        System.out.println("leche: 30 unid., minimo 5 unid.");
        System.out.println("DEBUG paso por queso");
        System.out.println("queso: 8 unid., minimo 5 unid.");
        System.out.println("DEBUG paso por yogur");
        System.out.println("yogur: 24 unid., minimo 5 unid.");
        System.out.println("harina: 15 unid., minimo 5 unid.");
        System.out.println("aceite: 9 unid., minimo 5 unid.");
        System.out.println("DEBUG paso por arroz");
        System.out.println("arroz: 40 unid., minimo 5 unid.");
        System.out.println("tomate: 55 unid., minimo 5 unid.");
    }

    public void imprimirCorto() {
        System.out.println("DEBUG entra a imprimirCorto");
        System.out.println("pan: 12 unid.");
        System.out.println("leche: 30 unid.");
        System.out.println("queso: 8 unid.");
    }

    public void imprimirViejo() {
        System.out.println("Inventario");
        System.out.println("----------");
        System.out.println("sin datos");
    }
}
