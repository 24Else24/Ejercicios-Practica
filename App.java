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
        boolean b = true;
        while (b) {
            System.out.println("========Bienvenido al sistema de inventario========");
            System.out.println("Que desea hacer?");
            System.out.println("1. Llenar matriz");
            System.out.println("2. Mostrar matriz");
            System.out.println("3. Cantidad Total de productos");
            System.out.println("4. Salir");
            switch (sc.nextInt()) {
                case 1:
                    r = m.LlenarMatriz(r);
                    break;
                case 2:
                    m.MostrarMatriz(r);
                    break;
                case 3:
                    m.CantidadTotal(r);
                    break;
                case 4:
                    System.out.println("Saliendo del sistema...");
                    b = false;
                    return;

                default:
                    System.out.println("Opcion no valida, por favor ingrese una opcion valida");
                    break;
            }
        }
    }
}
