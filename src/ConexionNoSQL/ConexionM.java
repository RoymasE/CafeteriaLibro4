
package ConexionNoSQL;


import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class ConexionM {

    
    
    
   public static MongoDatabase getConexion() {

        try {
            MongoClient cliente = MongoClients.create("mongodb://localhost:27017");

            MongoDatabase db = cliente.getDatabase("Cafeteria");

     

            return db;   // ← devolvemos la conexión

        } catch (Exception e) {
            System.out.println("Error en la conexión: " + e.getMessage());
            return null;
        }
    }
    
    
    
}