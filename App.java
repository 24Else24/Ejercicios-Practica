import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el numero de filas y columnas: ");
        int n = sc.nextInt();
        obj[][] r = new obj[n][n];
        metodos m = new metodos();
        boolean b = true;
        boolean i = true;
        while (b) {
            System.out.println("===============================");
            System.out.println("Bienvenido a manejo de inventario de tienda los olivos");
            System.out.println("Ingrese que desea hacer: ");
            System.out.println("1. Llenar inventario");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Organizar inventario por categoria");
            System.out.println("4. Salir");
            switch (sc.nextInt()) {
                case 1:
                    m.llenarInventario(r);
                    i = false;
                    break;
                case 2:
                    if (i) {
                        System.out.println("El inventario esta vacio, por favor llenelo primero.");
                    } else {
                        m.MostrarInventario(r);
                    }
                    break;
                case 3:
                    if (i) {
                        System.out.println("El inventario esta vacio, por favor llenelo primero.");
                    } else {
                        m.MostrarCategoria(r);
                    }
                    break;
                case 4:
                    b = false;
                    break;

                default:
                    System.out.println("Opcion invalida.");
                    break;
            }
        }
    }
}
