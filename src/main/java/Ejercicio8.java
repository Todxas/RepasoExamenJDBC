import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Ejercicio8 {
    public static void main(String[] args) {
        String sql = "INSERT INTO clientes (nombre, telefono, email) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.getConnection()){
            System.out.println("Conectado");
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(sql)){
                ps.setString(1, "Laura");
                ps.setString(2, "600111222");
                ps.setString(3,"laura@gmail.com");
                ps.executeUpdate();

                ps.setString(1, "Pedro");
                ps.setString(2, "600333444");
                ps.setString(3, "pedro@gmail.com");
                ps.executeUpdate();

                con.commit();
                System.out.println("Transaccion confirmada");
            }
            catch (SQLException e){
                con.rollback();
                System.out.println("Transacción cancelada");
                System.out.println(e.getMessage());
            }
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
