import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        meto m = new meto();
        System.out.println("Ingrese el tamaño de la matriz: ");
        int n = sc.nextInt();
        Obje[][] r1 = new Obje[n][n]; // matriz 1
        Obje[][] r2 = new Obje[n][n]; // matriz 2
        Obje[][] rr = new Obje[n * n][n * n]; // matriz resultante
        boolean b = true;
        boolean mll = false;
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
                    mll= true;
                    break;
                case 2:
                    if (mll) {
                        System.out.println("========================================");
                        m.MostrarMatriz(r1);
                        m.MostrarMatriz(r2);
                    }else
                    {
                        System.out.println("La matriz aun no fue llenada");
                    }
                    break;
                case 3:
                    if (mll) {
                        System.out.println("========================================");
                    m.fusion(r1, r2, rr);
                    m.MostrarMatriz(rr);
                    }else
                    {
                        System.out.println("La matriz aun no fue llenada");
                    }
                    break;
                case 4:
                    b = false;
                    break;

                default:
                    System.out.println("Opcion invalida intente nuevamente: ");
                    break;
            }
        }

    }
}
