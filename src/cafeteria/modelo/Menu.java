package cafeteria.modelo;

import java.util.List;

/** Productos que vende la cafetería hoy. */
public final class Menu {

    private Menu() {
        // Solo tiene un método estático; no se crean objetos Menu.
    }

    public static List<Producto> productosDelDia() {
        return List.of(
                new Bebida("Café americano", 2.50, 12, true),
                new Bebida("Chocolate", 3.00, 12, true),
                new Bebida("Jugo de mora", 3.20, 16, false),
                new Comida("Pandebono", 1.80, true),
                new Comida("Sándwich de pollo", 6.50, false),
                new Comida("Ensalada de frutas", 4.00, true));
    }
}
