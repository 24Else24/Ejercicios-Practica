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

    public Obje[][] fusion(Obje[][] r1, Obje[][] r2, Obje[][] rr) {
        for (int i = 0; i < r1.length; i++) {
            for (int j = 0; j < r1.length; j++) {
                for (int i2 = 0; i2 < r1.length; i2++) {
                    for (int j2 = 0; j2 < r1.length; j2++) {
                        if (r1[i][j].getDescripcion().trim().equalsIgnoreCase(r2[i2][j2].getDescripcion()) ) {
                            rr[i][j].setCantidad(r1[i][j].getCantidad()+r2[i2][j2].getCantidad());
                            rr[i][j].setDescripcion(r1[i][j].getDescripcion());
                            rr[i][j].setPrecio(r1[i][j].getPrecio());
                        }else if (rr[i][j].equals(null)) {
                            rr[i][j].setDescripcion(r1[i][j].getDescripcion());
                        }
                    }
                }
            }
        }

        return rr;
    }
}
