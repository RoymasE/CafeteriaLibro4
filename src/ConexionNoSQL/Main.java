
package ConexionNoSQL;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.internal.event.EventListenerHelper;

public class Main {

    public static void main(String[] args) {
      MongoDatabase md = ConexionM.getConexion(); 
      if (md != null){
          System.out.println("Conexion exitosa (*u*)");
      }else{
      
          System.out.println("No se conecto (*n*)");
      }
        
        
        
        
    }
    
}
