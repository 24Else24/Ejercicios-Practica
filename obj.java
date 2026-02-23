public class obj {
    private int Fila;
    private int Numasi;
    private double Precio;
    
    public obj() {
    }

    public obj(int fila, int numasi, double precio) {
        Fila = fila;
        Numasi = numasi;
        Precio = precio;
    }

    public int getFila() {
        return Fila;
    }

    public void setFila(int fila) {
        Fila = fila;
    }

    public int getNumasi() {
        return Numasi;
    }

    public void setNumasi(int numasi) {
        Numasi = numasi;
    }

    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double precio) {
        Precio = precio;
    }

    
}
