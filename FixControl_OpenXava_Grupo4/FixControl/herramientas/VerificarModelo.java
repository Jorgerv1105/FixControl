import java.sql.*;
import java.util.*;

/** Verificación de solo lectura sobre el perfil HSQLDB de laboratorio. */
public class VerificarModelo {
    private static final List<String> TABLAS = Arrays.asList(
        "CLIENTE", "DISPOSITIVO", "TECNICO", "CUENTA_USUARIO", "ORDEN_REPARACION", "EVENTO_AUDITORIA");

    public static void main(String[] args) throws SQLException {
        try (Connection db = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost:1666", "sa", "")) {
            db.setReadOnly(true);
            DatabaseMetaData meta = db.getMetaData();
            System.out.println("Motor: " + meta.getDatabaseProductName() + " " + meta.getDatabaseProductVersion());
            int totalFK = 0;
            for (String tabla : TABLAS) {
                try (ResultSet pk = meta.getPrimaryKeys(null, "PUBLIC", tabla)) {
                    if (!pk.next()) throw new IllegalStateException("Falta tabla o PK: " + tabla);
                    System.out.println(tabla + " | PK " + pk.getString("COLUMN_NAME"));
                }
                try (ResultSet claves = meta.getImportedKeys(null, "PUBLIC", tabla)) {
                    while (claves.next()) {
                        ++totalFK;
                        System.out.println("  " + claves.getString("FKCOLUMN_NAME") + " -> " +
                            claves.getString("PKTABLE_NAME") + "." + claves.getString("PKCOLUMN_NAME"));
                    }
                }
            }
            if (totalFK != 7) throw new IllegalStateException("Se esperaban 7 FK, se encontraron " + totalFK);
            System.out.println("6 tablas de dominio y 7 FK verificadas.");
            String sql = "SELECT o.folio, c.nombre, d.serie_imei, t.nombre, o.costo_usd, o.entrega, o.estado " +
                "FROM orden_reparacion o JOIN dispositivo d ON o.codigo_equipo=d.codigo_equipo " +
                "JOIN cliente c ON d.codigo_cliente=c.codigo_cliente JOIN tecnico t ON o.id_tecnico=t.id_tecnico " +
                "ORDER BY o.folio";
            try (Statement st = db.createStatement(); ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    for (int i = 1; i <= 7; i++) System.out.print((i == 1 ? "" : " | ") + rs.getString(i));
                    System.out.println();
                }
            }
        }
    }
}
