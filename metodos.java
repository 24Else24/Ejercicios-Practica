import java.util.Arrays;
import java.util.Scanner;

public class metodos {
    Scanner sc = new Scanner(System.in);

    public obj[][] LlenarMatriz(obj[][] r) {
        obj o = new obj();
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r.length; j++) {
                System.out.println("Estas en la fila: " + i);
                System.out.println("Estas en el asiento numero: " + j);
                System.out.println("ingrese el precio del asiento: ");
                o.setPrecio(sc.nextDouble());
                o.setFila(i);
                o.setNumasi(j);
            }
        }
        return r;
    }

    public void MostrarMatriz(obj[][] r){
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r.length; j++) {
                System.out.println("================================");
                System.out.println("Fila: " +r[i][j].getFila());
                System.out.println("Numero de Asiento: " +r[i][j].getNumasi());
                System.out.println("Precio: " +r[i][j].getPrecio());
                System.out.println("================================");
            }
        }
    }

    public obj[][] Ordenar (obj[][] r){
        Arrays.sort(r);
        return r;
    }
}
