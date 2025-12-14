package Dao.DaoConcretos;

import Dao.Iinsertar;
import Dao.Ivisualizar;
import Entidades.InventarioLibroTo;
import java.util.ArrayList;
//Importes complementarios 
import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.SQLException;
//import de conexion 
import ConexionSQL.Conexion;
//parte de mongo
import ConexionNoSQL.ConexionM;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import ConexionNoSQL.ConexionM;
import java.math.BigDecimal;

import org.bson.Document;

public class InventarioLibros implements Iinsertar<InventarioLibroTo>, Ivisualizar<InventarioLibroTo> {

    @Override
    public void Insertar(InventarioLibroTo o) {
        int confirmatorio = 0;
        //Parte del Posgresql
        String sql = "call sp_agregar_libro(?,?,?,?,?,?)";
        try (Connection conn = Conexion.getConexion(); CallableStatement cl = conn.prepareCall(sql)) {
            cl.setInt(1, o.getLibro_id());
            cl.setString(2, o.getTitulo());
            cl.setString(3, o.getAutor());
            cl.setBigDecimal(4, new BigDecimal(o.getPrecio()));
            cl.setInt(5, o.getStock());
            cl.setString(6, o.getGenero());
            cl.execute();
            System.out.println("Ejecucion correcta");
            confirmatorio = 1;

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage() + "(*n*)");
        }

        //Parte del mongo
        if (confirmatorio == 1) {
            try {

                MongoDatabase db = ConexionM.getConexion();
                if (db == null) {
                    System.out.println("No se encontro la conexion");
                    return;
                }

                MongoCollection<Document> col = db.getCollection("InventarioLibro");

                Document doc = new Document().append("idlibro", o.getLibro_id())
                        .append("titulo", o.getTitulo())
                        .append("autor", o.getAutor())
                        .append("precio", o.getPrecio())
                        .append("stock", o.getStock())
                        .append("genero", o.getGenero());
                col.insertOne(doc);
                System.out.println("Se ingreso correctamente");

            } catch (Exception e) {
                System.out.println("No se pudo ingresar a mongo: " + e.getMessage());
            }

        } else {
            System.out.println("Denegado (*\n/*)");
        }

    }

    @Override
    public ArrayList<InventarioLibroTo> Ver() {
        
ArrayList lista = new ArrayList();
        try{
        MongoDatabase db = ConexionM.getConexion();
         MongoCollection<Document> col = db.getCollection("InventarioLibro");
         for(Document doc: col.find()){
             InventarioLibroTo inventariol = new InventarioLibroTo();
         inventariol.setLibro_id(doc.getInteger("idlibro"));
         inventariol.setTitulo(doc.getString("titulo"));
         inventariol.setAutor(doc.getString("autor"));
         inventariol.setPrecio(doc.getDouble("precio"));
         inventariol.setStock(doc.getInteger("stock"));
         inventariol.setGenero(doc.getString("genero"));
         lista.add(inventariol);
         }
         System.out.println("Consulta completada");
        return lista;
            
        
        }catch(Exception e){
            System.out.println("Error: "+e.getMessage());
              return null;
        }
        
        
        
      
    }

    
    
    
    
}
