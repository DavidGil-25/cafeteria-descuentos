package datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import modelo.Bebida;
import modelo.Comida;
import modelo.Producto;

/** Conexión JDBC a SQLite con try-with-resources. */
public class ConexionBD {
    private static final String URL = "jdbc:sqlite:cafeteria.db";

    /** Intenta conectar, crear la tabla y hacer una consulta simple. */
    public static String probarConexion() {
        try (Connection con = DriverManager.getConnection(URL);
             Statement st = con.createStatement()) {
        

                
            st.execute("CREATE TABLE IF NOT EXISTS productos ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "nombre TEXT, precio REAL, tipo TEXT)");

            try (ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM productos")) {
                if (rs.next() && rs.getInt(1) == 0) {
                    st.execute("INSERT INTO productos(nombre, precio, tipo) VALUES "
                            + "('Café americano', 2.5, 'BEBIDA'),"
                            + "('Capuchino', 3.5, 'BEBIDA'),"
                            + "('Sándwich', 6.0, 'COMIDA'),"
                            + "('Croissant', 3.0, 'COMIDA')");
                }
            }

            StringBuilder sb = new StringBuilder("Conexión a la base de datos exitosa.\nProductos disponibles:\n");
            for (Producto p : listarProductos(con)) {
                sb.append(" - ").append(p.getDescripcion()).append("\n");
            }
            return sb.toString();

        } catch (SQLException e) {
            return "ERROR de conexión a la base de datos: " + e.getMessage();
        }
    }

    private static List<Producto> listarProductos(Connection con) throws SQLException {
        List<Producto> lista = new ArrayList<>();
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT nombre, precio, tipo FROM productos")) {
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                double precio = rs.getDouble("precio");
                lista.add("BEBIDA".equals(rs.getString("tipo"))
                        ? new Bebida(nombre, precio, "mediano")
                        : new Comida(nombre, precio, false));
            }
        }
        return lista;
    }
}
