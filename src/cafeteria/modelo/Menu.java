package cafeteria.modelo;

import java.util.List;

/** Productos que vende la cafetería hoy (precios en pesos colombianos). */
public final class Menu {

    private Menu() {
        // Solo tiene un método estático; no se crean objetos Menu.
    }

    public static List<Producto> productosDelDia() {
        return List.of(
                new Bebida("Tinto", 2_000, 7, true),
                new Bebida("Café con leche", 4_000, 12, true),
                new Bebida("Jugo de mora", 5_500, 16, false),
                new Comida("Pandebono", 3_000, true),
                new Comida("Empanada de carne", 3_000, false),
                new Comida("Sándwich de pollo", 12_000, false));
    }
}
