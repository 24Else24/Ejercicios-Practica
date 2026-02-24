import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        metodos m = new metodos();
        Scanner sc = new Scanner(System.in);
        obj[][] r = new obj[5][6];
        boolean salir = true;
        System.out.println("================================");
        while (salir) {
            System.out.println("1. Llenar matriz");
            System.out.println("2. Buscar Producto");
            System.out.println("3. Matriz de prueba");
            System.out.println("4. Salir");
            int opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    r = m.LlenarMatriz(r);
                    break;
                case 2:
                    m.buscar(r);
                    break;
                case 3:
                    r = m.Prueba(r);
                    break;
                case 4:
                    salir = false;
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }
}
