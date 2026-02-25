import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        meto m = new meto();
        System.out.println("Ingrese el tamaño de la matriz: ");
        int n = sc.nextInt();
        Obje[][] r1 = new Obje[n][n];
        Obje[][] r2 = new Obje[n][n];
        Obje[][] rr = new Obje[n * n][n];
        boolean b = true;
        while (b) {
            System.out.println("========================================");
            System.out.println("Bienvenido que desea realizar?: ");
            System.out.println("1) LLenar ambas matrices");
            System.out.println("2) Mostrar Ambas matrices");
            System.out.println("3) Fusionar ambas matrices y mostrar la resultante");
            System.out.println("4) Salir");
            switch (sc.nextInt()) {
                case 1:
                    m.LlenarMatriz(r1);
                    System.out.println("========================================");
                    m.LlenarMatriz(r2);
                    break;
                case 2:
                    System.out.println("========================================");
                    m.MostrarMatriz(r1);
                    m.MostrarMatriz(r2);
                    break;
                case 3:
                    
                    break;
                case 4:

                    break;

                default:
                    break;
            }
        }

    }
}
