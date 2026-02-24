import java.util.Arrays;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator;

public class metodos {
    Scanner sc = new Scanner(System.in);
    
    public obj[][] LlenarMatriz(obj[][] r) {
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r[i].length; j++) {
                System.out.println("Estas en la fila: " + (i+1));
                System.out.println("Estas en el asiento numero: " + (j+1));
                System.out.println("ingrese el precio del asiento: ");
                obj o = new obj();
                o.setPrecio(sc.nextDouble());
                o.setFila(i);
                o.setNumasi(j);
                r[i][j] = o;
            }
        }
        return r;
    }

    public void MostrarMatriz(obj[][] r){
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r[i].length; j++) {
                System.out.println("================================");
                System.out.println("Fila: " +(r[i][j].getFila()+1));
                System.out.println("Numero de Asiento: " +(r[i][j].getNumasi()+1));
                System.out.println("Precio: " +r[i][j].getPrecio());
                System.out.println("================================");
            }
        }
    }

    public obj[][] Ordenar (obj[][] r){
        // Asumimos que la matriz está completamente llena (no queremos nulls).
        int rows = r.length;
        int cols = r[0].length;

        // Aplanar la matriz en un array simple
        obj[] arr = new obj[rows * cols];
        int k = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[k++] = r[i][j];
            }
        }

        // Ordenar el array por precio ascendente usando Arrays.sort y un Comparator
        Arrays.sort(arr, Comparator.comparingDouble(obj::getPrecio));

        // Volver a llenar la matriz con los objetos ordenados (fila-major)
        k = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                obj item = arr[k++];
                // actualizar la posición interna del objeto
                item.setFila(i);
                item.setNumasi(j);
                r[i][j] = item;
            }
        }

        return r;
    }
}
