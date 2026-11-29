import java.sql.Connection;
import java.sql.PreparedStatement;

public class Ejercicio5 {
    public static void main(String[] args) {
        String ModificarCliente = "UPDATE clientes SET telefono = ? WHERE id = ?";
        String BorrarCliente = "DELETE FROM clientes WHERE id = ?";
        try (Connection con = ConexionBD.getConnection()){
            System.out.println("Conectado");
            PreparedStatement stmt = con.prepareStatement(ModificarCliente);
            //SET telefono
            stmt.setString(1, "1234");
            //WHERE id
            stmt.setInt(2, 2);

            int filas =  stmt.executeUpdate();
            System.out.println("clientes modificados = " + filas);
            PreparedStatement pstmt = con.prepareStatement(BorrarCliente);
            pstmt.setInt(1, 1);
            int filas2 =  pstmt.executeUpdate();
            System.out.println("clientes borrados = " + filas2);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
