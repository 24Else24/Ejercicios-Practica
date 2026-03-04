public class obj {
    private String Nombre;
    private double Peso;
    private int Categoria;

    public obj(String Nombre, double Peso, int Categoria) {
        this.Nombre = Nombre;
        this.Peso = Peso;
        this.Categoria = Categoria;
    }

    public obj() {
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public double getPeso() {
        return Peso;
    }

    public void setPeso(double peso) {
        Peso = peso;
    }

    public int getCategoria() {
        return Categoria;
    }

    public void setCategoria(int categoria) {
        Categoria = categoria;
    }

    

}
