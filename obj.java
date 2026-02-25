public class obj {
    private String Titulo;
    private String Autor;
    private double Precio;

    public obj(String Titulo, String Autor, double Precio) {
        this.Titulo = Titulo;
        this.Autor = Autor;
        this.Precio = Precio;
    }

    public obj() {
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String titulo) {
        Titulo = titulo;
    }

    public String getAutor() {
        return Autor;
    }

    public void setAutor(String autor) {
        Autor = autor;
    }

    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double precio) {
        Precio = precio;
    }

    
}
