import java.sql.*;

public class Ejercicio10 {
    public static void main(String[] args) {
        String sql = "SELECT * FROM clientes";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement pstm = con.prepareStatement(sql);
             ResultSet rs = pstm.executeQuery()){
            ResultSetMetaData datos = rs.getMetaData();
            for (int i = 1; i <= datos.getColumnCount(); i++){
                System.out.println("Nombre: " + datos.getColumnName(i));
                System.out.println("Tipo: " + datos.getColumnTypeName(i));
                System.out.println("--------------------");
            }
        } catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
