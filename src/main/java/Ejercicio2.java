import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class Ejercicio2 {
    public static void main(String[] args) {
        String QUERY1 =  """
    CREATE TABLE IF NOT EXISTS clientes (
        id INT AUTO_INCREMENT PRIMARY KEY,
        nombre VARCHAR(100) NOT NULL,
        telefono VARCHAR(20),
        email VARCHAR(100)
    )
    """;
        String QUERY2 = """
    INSERT INTO clientes (nombre, telefono, email)
    VALUES (?, ?, ?)
    """;
        try (Connection con = ConexionBD.getConnection()) {
            System.out.println("Conectado");
            Statement stmt = con.createStatement();
            stmt.execute(QUERY1);
            System.out.println("Tabla creada correctamente");
            PreparedStatement pstmt = con.prepareStatement(QUERY2);
            pstmt.setString(1,"Lope");
            pstmt.setString(2,"123");
            pstmt.setString(3,"carlos@gmail.com");
            pstmt.executeUpdate();
            System.out.println("Clientes agregados");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
