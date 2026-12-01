package cafeteria.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Conexión con la base de datos local SQLite (archivo cafeteria.db).
 *
 * Todos los métodos usan try-with-resources: Java cierra solo la conexión,
 * la sentencia y el resultado, aunque ocurra un error. Si algo falla, se
 * lanza SQLException para que la ventana muestre el mensaje.
 */
public class ConexionBD {

    private static final String CREAR_TABLA =
            "CREATE TABLE IF NOT EXISTS pedidos ("
            + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
            + " monto REAL NOT NULL,"
            + " descuento REAL NOT NULL,"
            + " total_final REAL NOT NULL,"
            + " fecha TEXT NOT NULL)";

    private static final String CONSULTA_PRUEBA =
            "SELECT sqlite_version(), COUNT(*) FROM pedidos";

    private static final String INSERTAR_PEDIDO =
            "INSERT INTO pedidos (monto, descuento, total_final, fecha) VALUES (?, ?, ?, ?)";

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final String url;

    public ConexionBD(String url) {
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    /**
     * Se conecta, crea la tabla si no existe y hace una consulta simple.
     *
     * @return mensaje con la versión de SQLite y los pedidos guardados
     * @throws SQLException si no se puede conectar o consultar
     */
    public String probarConexion() throws SQLException {
        try (Connection conexion = DriverManager.getConnection(url);
             Statement sentencia = conexion.createStatement()) {

            sentencia.execute(CREAR_TABLA);

            try (ResultSet resultado = sentencia.executeQuery(CONSULTA_PRUEBA)) {
                resultado.next();
                return "Conexión exitosa con SQLite " + resultado.getString(1)
                        + ". Pedidos guardados: " + resultado.getInt(2) + ".";
            }
        }
    }

    /** Guarda un pedido calculado en la tabla pedidos. */
    public void guardarPedido(double monto, double descuento, double totalFinal)
            throws SQLException {
        try (Connection conexion = DriverManager.getConnection(url);
             PreparedStatement sentencia = conexion.prepareStatement(INSERTAR_PEDIDO)) {

            sentencia.setDouble(1, monto);
            sentencia.setDouble(2, descuento);
            sentencia.setDouble(3, totalFinal);
            sentencia.setString(4, LocalDateTime.now().format(FORMATO_FECHA));
            sentencia.executeUpdate();
        }
    }
}
