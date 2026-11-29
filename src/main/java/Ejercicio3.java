import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Ejercicio3 {
    public static void main(String[] args) {
        String sql = "select * from clientes";
        try (Connection con = ConexionBD.getConnection()){
            System.out.println("Conectado");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()){
                System.out.println("DNI " + rs.getString(1));
                System.out.println("Nombre " + rs.getString(2));
                System.out.println("Telefono " + rs.getString(3));
                System.out.println("Email " + rs.getString(4));
                System.out.println("-------------------------------");
            }
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
