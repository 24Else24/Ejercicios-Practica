import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el numero de filas de la matriz");
        int x = sc.nextInt();
        System.out.println("Ingrese el numero de columnas de la matriz");
        int y = sc.nextInt();
        obj[][] r = new obj[x][y];
        metodos m = new metodos();
        boolean matrizLlena = false;
        boolean b = true;
        while (b) {
            System.out.println("===============================");
            System.out.println("1. Llenar matriz");
            System.out.println("2. Buscar mayor precio");
            System.out.println("3. Salir");
            switch (sc.nextInt()) {
                case 1:
                    r = m.LlenarMatriz(r);
                    matrizLlena = true;
                    break;
                case 2:
                    if (matrizLlena) {
                        m.Buscar(r);
                    } else {
                        System.out.println("La matriz no está llena aún."); 
                    }
                    break;
                case 3:
                    b = false;
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }
}
