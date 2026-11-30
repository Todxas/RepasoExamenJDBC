import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Ejercicio9 {
    public static void main(String[] args) {
        try (Connection con = ConexionBD.getConnection()){
            CallableStatement cs = con.prepareCall("{CALL listarClientes()}");
            ResultSet rs = cs.executeQuery();
            while (rs.next()) {
                System.out.println("Nombre: "+rs.getString("nombre"));
                System.out.println("email: "+rs.getString("email"));
            }
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
