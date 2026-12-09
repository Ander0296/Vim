package tienda;

/**
 * Lista de precios de la tienda. NO se edita: solo se consulta.
 */
public class Precios {

    // Frutas
    public static final double MANZANA = 1.20;
    public static final double PERA = 1.45;
    public static final double BANANA = 0.85;
    public static final double NARANJA = 1.10;
    public static final double UVA = 3.40;
    public static final double KIWI = 2.75;

    // Verduras
    public static final double TOMATE = 1.90;
    public static final double LECHUGA = 0.95;
    public static final double ZANAHORIA = 0.70;
    public static final double CEBOLLA = 0.60;
    public static final double PAPA = 0.55;
    public static final double ZAPALLO = 1.35;

    // Lácteos
    public static final double LECHE = 1.05;
    public static final double QUESO = 6.80;
    public static final double YOGUR = 0.99;
    public static final double MANTECA = 2.30;

    // Panadería
    public static final double PAN = 1.60;
    public static final double FACTURAS = 4.25;
    public static final double GALLETITAS = 2.15;

    public static String formatear(String nombre, double precio) {
        String linea = String.format("%-10s $%6.2f", nombre, precio);
        return linea.toUpperCase();
    }
}
