package Entidades; 

public class InventarioLibroTo{


    int libro_id; 
    String titulo; 
    String autor; 
    double precio; 
    int stock; 
    String genero; 

    public InventarioLibroTo() {
    }

    public InventarioLibroTo(int libro_id, String titulo, String autor, double precio, int stock, String genero ) {
        this.libro_id = libro_id;
        this.titulo = titulo;
        this.autor = autor;
        this.precio = precio;
        this.stock = stock;
        this.genero = genero;
      
    }

    public String getAutor() {
        return autor;
    }

    public String getGenero() {
        return genero;
    }

    public int getLibro_id() {
        return libro_id;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setLibro_id(int libro_id) {
        this.libro_id = libro_id;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return "InventarioLibroTo{" + "libro_id=" + libro_id + ", titulo=" + titulo + ", autor=" + autor + ", precio=" + precio + ", stock=" + stock + ", genero=" + genero + '}';
    }


    
}
