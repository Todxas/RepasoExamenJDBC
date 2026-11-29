import java.sql.Connection;

public class Ejercicio1 {
    public static void main(String[] args) {
        try (Connection con = ConexionBD.getConnection()){
            System.out.println("Conectado");
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
