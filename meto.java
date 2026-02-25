import java.util.Scanner;
public class meto {
    Scanner sc = new Scanner(System.in);

    public Obje[][] LlenarMatriz(Obje[][] r) {
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r.length; j++) {
                Obje o = new Obje();
                System.out.println("Ingrese la descripcion");
                o.setDescripcion(sc.next());
                System.out.println("ingrese la cantidad ");
                o.setCantidad(sc.nextInt());
                System.out.println("Ingrese el precio ");
                o.setPrecio(sc.nextDouble());
                r[i][j] = o;
            }
        }
        return r;
    }
    public void MostrarMatriz(Obje[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                System.out.println("Descripcion: " + m[i][j].getDescripcion());
                System.out.println("Cantidad: " + m[i][j].getCantidad());
                System.out.println("Precio: " + m[i][j].getPrecio());
                System.out.println("========================================\n");
            }

        }
    }
}
