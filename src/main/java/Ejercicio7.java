import java.sql.Connection;
import java.sql.SQLException;

public class Ejercicio7 {
    public static void main(String[] args) {
        try (Connection con = ConexionBD.getConnection()){
            System.out.println("Conectado");
        }
        catch (SQLException e){
            System.out.println("Mensaje: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("Código: " + e.getErrorCode());
        }
    }
}
