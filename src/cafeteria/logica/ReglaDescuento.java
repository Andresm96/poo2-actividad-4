package cafeteria.logica;

/**
 * Regla para calcular el descuento de un pedido.
 *
 * Es una interfaz funcional: tiene un solo método abstracto, así que
 * cada regla se puede escribir como una expresión lambda.
 */
@FunctionalInterface
public interface ReglaDescuento {

    /**
     * @param total valor del pedido antes del descuento
     * @return dinero que se descuenta (0 si la regla no aplica)
     */
    double calcularDescuento(double total);
}
