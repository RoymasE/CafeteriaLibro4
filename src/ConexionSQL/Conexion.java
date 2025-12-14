
package ConexionSQL;
import java.sql.Connection; 
import java.sql.DriverManager; 
import java.sql.SQLException; 



public class Conexion {
  static String URL = "jdbc:postgresql://localhost:5432/Cafeteria"; // Si el nombre es en minúsculas
    static String USER = "MewMew2"; 
    static String PASS = "admin"; 
    
    
      public static Connection getConexion() {
        Connection con = null;

        try {
            // Cargar el driver (opcional en Java 8+, pero recomendado)
            Class.forName("org.postgresql.Driver");

            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conexión exitosa a PostgreSQL");
        } catch (SQLException e) {
            System.out.println("❌ Error SQL: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("❌ No se encontró el driver JDBC de PostgreSQL");
        }

        return con;
    }

   
    
    
    
    
}
