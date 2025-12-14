package Entidades; 

public class ProductosCafeteriaTo{

    int producto_id; 
    String nombre; 
    String descripcion; 
    String tipo_producto; 
    double precio; 
    int disponible; 

    public ProductosCafeteriaTo() {
    }

    public ProductosCafeteriaTo(int producto_id, String nombre, String descripcion, String tipo_producto, double precio, int disponible ) {
        this.producto_id = producto_id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tipo_producto = tipo_producto;
        this.precio = precio;
        this.disponible = disponible;
       
    }

    public String getDescripcion() {    
        return descripcion;
    }

    public int getDisponible() {
        return disponible;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getProducto_id() {
        return producto_id;
    }

    public String getTipo_producto() {
        return tipo_producto;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setDisponible(int disponible) {
        this.disponible = disponible;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setProducto_id(int producto_id) {
        this.producto_id = producto_id;
    }

    public void setTipo_producto(String tipo_producto) {
        this.tipo_producto = tipo_producto;
    }

    @Override
    public String toString() {
        return "ProductosCafeteriaTo{" + "producto_id=" + producto_id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", tipo_producto=" + tipo_producto + ", precio=" + precio + ", disponible=" + disponible + '}';
    }



}