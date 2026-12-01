package cafeteria.modelo;

/** Una bebida de la cafetería. Hereda de Producto. */
public class Bebida extends Producto {

    private final int tamanoOnzas;
    private final boolean caliente;

    public Bebida(String nombre, double precio, int tamanoOnzas, boolean caliente) {
        super(nombre, precio);
        this.tamanoOnzas = tamanoOnzas;
        this.caliente = caliente;
    }

    public int getTamanoOnzas() {
        return tamanoOnzas;
    }

    public boolean isCaliente() {
        return caliente;
    }

    @Override
    public String getTipo() {
        return "Bebida";
    }

    @Override
    public String getDetalle() {
        return (caliente ? "caliente" : "fría") + ", " + tamanoOnzas + " oz";
    }
}
