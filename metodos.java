import java.util.Arrays;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator;

public class metodos {
    Scanner sc = new Scanner(System.in);

    public obj[][] LlenarMatriz(obj[][] r) {
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r[i].length; j++) {
                obj o = new obj();
                System.out.println("Ingrese el titulo del producto");
                o.setTitulo(sc.next());
                System.out.println("Ingrese el autor del producto");
                o.setAutor(sc.next());
                System.out.println("Ingrese el precio del producto");
                o.setPrecio(sc.nextDouble());
                r[i][j] = o;
            }
        }
        return r;
    }

    public void Buscar(obj[][] r) {
        Ordenar(r);
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r[i].length; j++) {
                if (i == r.length - 1 && j == r[i].length - 1) {
                    System.out.println("El producto con el mayor precio es:");
                    System.out.println("Titulo: " + r[i][j].getTitulo());
                    System.out.println("Autor: " + r[i][j].getAutor());
                    System.out.println("Precio: " + r[i][j].getPrecio());
                }
            }
        }
    }

    private obj[][] Ordenar(obj[][] r) {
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
                r[i][j] = item;
            }
        }

        return r;
    }
}
