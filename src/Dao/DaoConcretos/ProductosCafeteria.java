package Dao.DaoConcretos;

import Dao.Iinsertar;
import Dao.Ivisualizar;
import Entidades.ProductosCafeteriaTo;
import java.util.ArrayList;
//Importes necesarios 
import java.util.ArrayList;
import Entidades.ProductosCafeteriaTo;
//Importes necesarios para SQL 
import ConexionSQL.Conexion;
import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.SQLException;
//Importaciones necesarias para Mongo DB 
import ConexionNoSQL.ConexionM;
import Entidades.InventarioLibroTo;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import java.math.BigDecimal;
import java.math.BigInteger;

import org.bson.Document;
import java.math.BigDecimal;
public class ProductosCafeteria implements Iinsertar<ProductosCafeteriaTo>, Ivisualizar<ProductosCafeteriaTo> {

    @Override
    public void Insertar(ProductosCafeteriaTo o) {
        String sql = "call sp_agregar_producto(?,?,?,?,?,?)";
        int confirmatorio = 0;
        //Ingresar a posgresql 
        try (Connection conn = Conexion.getConexion(); CallableStatement call = conn.prepareCall(sql)) {
            call.setInt(1, o.getProducto_id());
            call.setString(2, o.getNombre());
            call.setString(3, o.getDescripcion());
            call.setString(4, o.getTipo_producto());
            call.setBigDecimal(5, new BigDecimal(o.getPrecio()));
            call.setInt(6, o.getDisponible());
            call.execute();
            System.out.println("Ingresado a posgresql corectamente (*u*)");

        } catch (SQLException e) {
            System.out.println("No se pudo ingreasr a posgresql " + e.getMessage());
        }

        if (confirmatorio == 0) {
            try {
                MongoDatabase db = ConexionM.getConexion();
                if (db == null) {
                    System.out.println("No se encontro conexion");
                    return;
                }

                MongoCollection<Document> col = db.getCollection("ProductosCafeteria");
                Document doc = new Document().append("idproducto", o.getProducto_id())
                        .append("nombre", o.getNombre())
                        .append("descripcion", o.getDescripcion())
                        .append("tipoproducto", o.getTipo_producto())
                        .append("precio", o.getPrecio())
                        .append("disponible", o.getDisponible());
                col.insertOne(doc);
                System.out.println("Se ingreso correctamente");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Proceso fallido (*n*)");
        }
    }

    @Override
    public ArrayList<ProductosCafeteriaTo> Ver() {

     
        ArrayList lista = new ArrayList();
        try {
            MongoDatabase db = ConexionM.getConexion();
            MongoCollection<Document> col = db.getCollection("ProductosCafeteria");
            for (Document doc : col.find()) {
                   ProductosCafeteriaTo producto = new ProductosCafeteriaTo();
                producto.setProducto_id(doc.getInteger("idproducto"));
                producto.setNombre(doc.getString("nombre"));
                producto.setDescripcion(doc.getString("descripcion"));
                producto.setTipo_producto(doc.getString("tipoproducto"));
                producto.setPrecio(doc.getDouble("precio"));
                producto.setDisponible(doc.getInteger("disponible"));
                lista.add(producto);
            }
            System.out.println("Se ingreso correctamente");
            return lista;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }

}
