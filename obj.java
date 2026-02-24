public class obj {
    private String Nombre;
    private int Cantidad;

    public obj() {
    }

    public obj(String Nombre, double Precio, int Cantidad, int Fila, int Columna) {
        this.Nombre = Nombre;
        this.Cantidad = Cantidad;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int cantidad) {
        Cantidad = cantidad;
    }

    
}
