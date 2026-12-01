package cafeteria;

import java.util.List;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import cafeteria.logica.CalculadoraDescuentos;
import cafeteria.logica.ReglasDescuento;
import cafeteria.modelo.Menu;
import cafeteria.persistencia.ConexionBD;
import cafeteria.vista.VentanaDescuentos;

/**
 * AA4. Proyecto integrador - Programación Orientada a Objetos II (IU Digital).
 *
 * Punto de entrada: crea el modelo, la conexión y la ventana, y los une.
 */
public class App {

    private static final String URL_POR_DEFECTO = "jdbc:sqlite:cafeteria.db";

    public static void main(String[] args) {
        // Se puede pasar otra URL al ejecutar (la uso para probar el error de conexión).
        String url = args.length > 0 ? args[0] : URL_POR_DEFECTO;

        // Reglas activas. Para agregar una nueva, se suma a esta lista
        // y no hay que cambiar ninguna otra clase.
        CalculadoraDescuentos calculadora = new CalculadoraDescuentos(
                List.of(ReglasDescuento.QUINCE_POR_CIENTO));
        ConexionBD conexionBD = new ConexionBD(url);

        SwingUtilities.invokeLater(() -> {
            usarAparienciaDelSistema();
            new VentanaDescuentos(calculadora, conexionBD, Menu.productosDelDia())
                    .setVisible(true);
        });
    }

    /** Usa el aspecto de ventanas de Windows; si no se puede, deja el de Java. */
    private static void usarAparienciaDelSistema() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // No pasa nada: se queda con el aspecto por defecto.
        }
    }
}
