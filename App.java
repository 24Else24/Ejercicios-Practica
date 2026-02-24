import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        metodos m = new metodos();
        System.out.println("Ingrese el numero de filas:");
        int f = sc.nextInt();
        System.out.println("Ingrese el numero de asientos: ");
        int n = sc.nextInt();
        obj[][] r = new obj[f][n];
        boolean b = true;
        boolean llenado = false;
        while (b) {
            System.out.println("================================");
            System.out.println("Ingrese que desea hacer: ");
            System.out.println("1) Llenar matriz");
            System.out.println("2) Mostrar matriz");
            System.out.println("3) Ordenar matriz");
            System.out.println("4) salir");
            switch (sc.nextInt()) {
                case 1:
                    m.LlenarMatriz(r);
                    llenado = true;
                    break;
                case 2:
                    if (llenado) {
                        m.MostrarMatriz(r);
                    } else {
                        System.out.println("Primero debe llenar la matriz.");
                    }
                    break;
                case 3:
                    if (llenado) {
                        m.Ordenar(r);
                    } else {
                        System.out.println("Primero debe llenar la matriz.");
                    }
                    break;
                case 4:
                    b=false;
                    break;

                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        }
    }
}
