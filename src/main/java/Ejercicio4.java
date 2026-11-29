import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Ejercicio4 {
    public static void main(String[] args) {
        String sql = "select * from clientes ";
        try (Connection con = ConexionBD.getConnection()){
            System.out.println("Conectado");
            Statement st = con.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            ResultSet rs = st.executeQuery(sql);
            if(rs.first()){
                System.out.println("primer cliente: " + rs.getString("nombre"));
            }
            if(rs.last()){
                System.out.println("ultimo cliente: " + rs.getString("nombre"));
            }
            if (rs.absolute(2)){
                System.out.println("Segundo cliente: " + rs.getString("nombre"));
            }
            if (rs.previous()){
                System.out.println("Cliente anterior: " + rs.getString("nombre"));
            }
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
