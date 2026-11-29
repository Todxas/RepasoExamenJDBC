import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Ejercicio6 {
    public static void main(String[] args) {
        String sql = "SELECT * FROM clientes WHERE id = ?";
        try (Connection con = ConexionBD.getConnection()){
            System.out.println("Conectado");
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,2 );
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Teléfono: " + rs.getString("telefono"));
                System.out.println("Email: " + rs.getString("email"));
            } else {
                System.out.println("Cliente no encontrado");
            }
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
