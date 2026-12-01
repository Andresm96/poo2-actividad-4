package cafeteria.logica;

/**
 * Reglas de descuento de la cafetería, escritas como expresiones lambda.
 *
 * Para crear una regla nueva solo se agrega otra constante aquí (u otra
 * clase que implemente ReglaDescuento). CalculadoraDescuentos y la
 * ventana no se modifican: principio abierto/cerrado.
 */
public final class ReglasDescuento {

    public static final double MONTO_MINIMO = 10_000;   // pesos colombianos
    public static final double PORCENTAJE = 0.15;       // 15 %

    /** Si el total es mayor a $10.000 se descuenta el 15 %; si no, el 0 %. */
    public static final ReglaDescuento QUINCE_POR_CIENTO =
            total -> total > MONTO_MINIMO ? total * PORCENTAJE : 0.0;

    private ReglasDescuento() {
        // Solo guarda constantes; no se crean objetos.
    }
}
