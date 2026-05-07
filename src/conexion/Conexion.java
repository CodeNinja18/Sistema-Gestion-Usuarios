package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    // =========================================
    // DATOS DE CONEXIÓN
    // =========================================
    private static final String URL =
            "jdbc:mysql://localhost:3307/login_system";

    private static final String USUARIO = "root";

    private static final String PASSWORD = "";

    // =========================================
    // MÉTODO DE CONEXIÓN
    // =========================================
    public static Connection getConectar() {

        Connection cn = null;

        try {

            cn = DriverManager.getConnection(
                    URL,
                    USUARIO,
                    PASSWORD
            );

            System.out.println("✅ Conexión exitosa");

        } catch (Exception ex) {

            System.out.println("❌ Error de conexión: "
                    + ex.getMessage());
        }

        return cn;
    }
}