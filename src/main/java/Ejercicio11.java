import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Ejercicio11 {
    public static void main(String[] args) {
        try (Connection con = ConexionBD.getConnection()) {
            DatabaseMetaData datos = con.getMetaData();
            try (ResultSet rs = datos.getTables("tienda_informatica", null, "%", null)) {
                while (rs.next()) {
                    System.out.println(rs.getString("TABLE_NAME"));
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
