package cafeteria.modelo;

/**
 * Clase base de todo lo que vende la cafetería.
 *
 * Es abstracta porque no existe un "producto" suelto: siempre es una
 * Bebida o una Comida. Cada clase hija dice qué tipo es y cuál es su
 * detalle (polimorfismo).
 */
public abstract class Producto {

    private final String nombre;
    private final double precio;

    protected Producto(String nombre, double precio) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El producto necesita un nombre");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    /** Cada clase hija responde qué tipo de producto es. */
    public abstract String getTipo();

    /** Cada clase hija agrega su propio detalle. */
    public abstract String getDetalle();

    /**
     * Texto que se muestra en el menú. Es igual para todos, pero llama a
     * getTipo() y getDetalle(), que cada hija cambia a su manera.
     */
    public String descripcion() {
        return "[" + getTipo() + "] " + nombre + " (" + getDetalle() + ")";
    }
}
