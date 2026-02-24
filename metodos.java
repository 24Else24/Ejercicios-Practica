import java.util.Scanner;
public class metodos {
    Scanner sc = new Scanner(System.in);

    public obj[][] LlenarMatriz(obj[][] r) {
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r[i].length; j++) {
                obj o = new obj();
                System.out.println("Ingrese el nombre del producto en la fila " + (i+1) + " columna " + (j+1));
                o.setNombre(sc.next());
                System.out.println("Ingrese la cantidad del producto en la fila " + (i+1) + " columna " + (j+1));
                o.setCantidad(sc.nextInt());
                r[i][j] = o;
            }
        }
        return r;
    }

    public void MostrarMatriz(obj[][] r){
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r[i].length; j++) {
                System.out.println("================================");
                System.out.println("Producto en la fila " + (i+1) + " columna " + (j+1));
                System.out.println("Nombre: " + r[i][j].getNombre());
                System.out.println("Cantidad: " + r[i][j].getCantidad());
                System.out.println("================================");
            }
        }
    }

    public void CantidadTotal(obj[][] r){
        int total = 0;
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r[i].length; j++) {
                total += r[i][j].getCantidad();
            }
        }
        System.out.println("La cantidad total de productos es: " + total);
    }
}
