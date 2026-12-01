package cafeteria.vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.sql.SQLException;
import java.util.List;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import cafeteria.logica.CalculadoraDescuentos;
import cafeteria.modelo.Producto;
import cafeteria.persistencia.ConexionBD;

/**
 * Ventana de la aplicación (la vista).
 *
 * Solo lee lo que escribe el usuario y muestra resultados. El cálculo lo
 * hace CalculadoraDescuentos y la base de datos la maneja ConexionBD, así
 * la vista y el modelo quedan separados (bajo acoplamiento).
 */
public class VentanaDescuentos extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final Locale COLOMBIA = Locale.forLanguageTag("es-CO");
    /** Hasta 9 cifras y, si quiere, coma o punto con 1 o 2 decimales. */
    private static final String FORMATO_MONTO = "\\d{1,9}([.,]\\d{1,2})?";

    private final transient CalculadoraDescuentos calculadora;
    private final transient ConexionBD conexionBD;

    private final JTextField campoMonto = new JTextField(10);
    private final JButton botonCalcular = new JButton("Calcular Descuento");
    private final JTextArea areaResultado = new JTextArea(24, 62);

    private boolean baseDatosDisponible;
    private int numeroPedido;

    public VentanaDescuentos(CalculadoraDescuentos calculadora, ConexionBD conexionBD,
                             List<Producto> menu) {
        super("Cafetería - Descuentos en pedidos");
        this.calculadora = calculadora;
        this.conexionBD = conexionBD;

        construirInterfaz();
        mostrarMenu(menu);
        conectarBaseDatos();
    }

    /** Arma la ventana: un JPanel con el campo, el botón y el área de texto. */
    private void construirInterfaz() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel panelEntrada = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        panelEntrada.add(new JLabel("Monto total del pedido ($):"));
        panelEntrada.add(campoMonto);
        panelEntrada.add(botonCalcular);

        areaResultado.setEditable(false);
        areaResultado.setLineWrap(true);       // las líneas largas bajan de renglón
        areaResultado.setWrapStyleWord(true);
        areaResultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane panelDesplazable = new JScrollPane(areaResultado);
        panelDesplazable.setBorder(
                BorderFactory.createTitledBorder("Resultado y mensajes de conexión"));

        panelPrincipal.add(panelEntrada, BorderLayout.NORTH);
        panelPrincipal.add(panelDesplazable, BorderLayout.CENTER);
        add(panelPrincipal);

        // Evento del botón: ActionListener escrito como lambda.
        botonCalcular.addActionListener(evento -> calcularDescuento());
        // Al presionar Enter en el campo pasa lo mismo que con el botón.
        campoMonto.addActionListener(evento -> calcularDescuento());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    /** Muestra los productos. Cada uno se describe a su manera (polimorfismo). */
    private void mostrarMenu(List<Producto> menu) {
        escribir("=== Menú de la cafetería ===");
        menu.forEach(producto -> escribir(String.format(COLOMBIA, "%-44s %8s",
                producto.descripcion(), dinero(producto.getPrecio()))));
        escribir("Pedidos de más de $10 tienen 15 % de descuento.");
        escribir("");
    }

    /** Al iniciar: intenta conectarse a la base de datos y avisa el resultado. */
    private void conectarBaseDatos() {
        escribir("Conectando a la base de datos (" + conexionBD.getUrl() + ")...");
        try {
            escribir(conexionBD.probarConexion());
            baseDatosDisponible = true;
        } catch (SQLException e) {
            baseDatosDisponible = false;
            escribir("ERROR: no se pudo conectar a la base de datos.");
            escribir("Detalle: " + e.getMessage());
            escribir("Puede calcular descuentos, pero los pedidos no se guardarán.");
        }
        escribir("");
    }

    /** Lo que hace el botón "Calcular Descuento". */
    private void calcularDescuento() {
        // 1. Obtener el monto del JTextField.
        String texto = campoMonto.getText().trim();
        if (texto.startsWith("-")) {
            escribir("Aviso: el monto no puede ser negativo.");
            escribir("");
            return;
        }
        // Solo números, con coma o punto y máximo dos decimales. Así no pasan
        // textos que Java sí convierte, como "NaN", "Infinity" o "10d".
        if (!texto.matches(FORMATO_MONTO)) {
            escribir("Aviso: \"" + texto + "\" no es un monto válido. "
                    + "Escriba solo números (máximo dos decimales), por ejemplo 12,50");
            escribir("");
            return;
        }
        double monto = Double.parseDouble(texto.replace(',', '.'));

        // 2. Aplicar la lógica lambda (la calculadora usa la regla del 15 %).
        double descuento = calculadora.calcularDescuento(monto);
        double totalFinal = calculadora.calcularTotalFinal(monto);
        long porcentaje = monto > 0 ? Math.round(descuento * 100 / monto) : 0;

        // 3. Mostrar el monto final en la GUI.
        numeroPedido++;
        escribir("--- Pedido " + numeroPedido + " ---");
        escribir(fila("Monto ingresado:", monto));
        escribir(fila("Descuento (" + porcentaje + " %):", descuento));
        escribir(fila("TOTAL A PAGAR:", totalFinal));
        guardarPedido(monto, descuento, totalFinal);
        escribir("");

        campoMonto.selectAll();
        campoMonto.requestFocusInWindow();
    }

    private void guardarPedido(double monto, double descuento, double totalFinal) {
        if (!baseDatosDisponible) {
            escribir("(No se guardó: no hay conexión con la base de datos.)");
            return;
        }
        try {
            conexionBD.guardarPedido(monto, descuento, totalFinal);
            escribir("Pedido guardado en la base de datos.");
        } catch (SQLException e) {
            escribir("ERROR al guardar el pedido: " + e.getMessage());
        }
    }

    private void escribir(String linea) {
        areaResultado.append(linea + "\n");
        areaResultado.setCaretPosition(areaResultado.getDocument().getLength());
    }

    /** Una fila con el texto a la izquierda y el valor alineado a la derecha. */
    private static String fila(String texto, double valor) {
        return String.format("%-20s %12s", texto, dinero(valor));
    }

    private static String dinero(double valor) {
        return String.format(COLOMBIA, "$%,.2f", valor);
    }
}
