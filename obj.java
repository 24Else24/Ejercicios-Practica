public class obj {
    private String Nombre;
    private double Precio;
    private int Cantidad;
    private int Fila;
    private int Columna;
    
    public obj() {
    }

    

    public obj(String nombre, double precio, int cantidad, int fila, int columna) {
        Nombre = nombre;
        Precio = precio;
        Cantidad = cantidad;
        Fila = fila;
        Columna = columna;
    }



    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double precio) {
        Precio = precio;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int cantidad) {
        Cantidad = cantidad;
    }

    public int getFila() {
        return Fila;
    }

    public void setFila(int fila) {
        Fila = fila;
    }

    public int getColumna() {
        return Columna;
    }

    public void setColumna(int columna) {
        Columna = columna;
    }

    

}
