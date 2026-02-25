public class Obje {
    private String Descripcion;
    private int Cantidad;
    private Double Precio;
    
    public Obje() {
    }

    public Obje(String descripcion, int cantidad, Double precio) {
        Descripcion = descripcion;
        Cantidad = cantidad;
        Precio = precio;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int cantidad) {
        Cantidad = cantidad;
    }

    public Double getPrecio() {
        return Precio;
    }

    public void setPrecio(Double precio) {
        Precio = precio;
    }

    
}
