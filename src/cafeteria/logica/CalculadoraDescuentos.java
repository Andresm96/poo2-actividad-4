package cafeteria.logica;

import java.util.List;

/**
 * Aplica las reglas de descuento a un total.
 *
 * No sabe cuáles reglas existen: las recibe en el constructor. Por eso se
 * pueden agregar reglas nuevas sin cambiar esta clase (abierto/cerrado).
 * Tampoco sabe nada de la ventana: es parte del modelo.
 */
public class CalculadoraDescuentos {

    private final List<ReglaDescuento> reglas;

    public CalculadoraDescuentos(List<ReglaDescuento> reglas) {
        this.reglas = List.copyOf(reglas);
    }

    /**
     * Prueba todas las reglas y devuelve el descuento más alto.
     * Los descuentos no se suman entre sí.
     */
    public double calcularDescuento(double total) {
        if (Double.isNaN(total) || Double.isInfinite(total) || total < 0) {
            throw new IllegalArgumentException("El monto debe ser un número positivo");
        }
        double descuento = reglas.stream()
                .mapToDouble(regla -> regla.calcularDescuento(total))
                .max()
                .orElse(0.0);
        return redondear(descuento);
    }

    /** Total que paga el cliente después del descuento. */
    public double calcularTotalFinal(double total) {
        return redondear(total - calcularDescuento(total));
    }

    /** Deja el valor en pesos enteros (en Colombia no se usan centavos). */
    private static double redondear(double valor) {
        return Math.round(valor);
    }
}
