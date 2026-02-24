import java.util.Scanner;

public class metodos {
    obj o = new obj();
    Scanner sc = new Scanner(System.in);

    public obj[][] LlenarMatriz(obj[][] r) {
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r[i].length; j++) {
                System.out.println("Ingrese el nombre del producto: ");
                o.setNombre(sc.next());
                System.out.println("Ingrese el precio del producto: ");
                o.setPrecio(sc.nextDouble());
                System.out.println("Ingrese la cantidad del producto: ");
                o.setCantidad(sc.nextInt());
                o.setFila(i);
                o.setColumna(j);
                r[i][j] = o;
            }
        }
        return r;
    }

    public void buscar(obj[][] r) {
        boolean encontrado = false;
        System.out.println("Ingrese el nombre del producto a buscar:");
        String nombreBuscado = sc.next();
        System.out.println("================================");
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r[i].length; j++) {
                if (r[i][j].getNombre().trim().equalsIgnoreCase(nombreBuscado.trim())) {
                    System.out.println("Producto encontrado: " + r[i][j].getNombre());
                    System.out.println("Precio: " + r[i][j].getPrecio());
                    System.out.println("Cantidad: " + r[i][j].getCantidad());
                    System.out.println("Fila: " + (r[i][j].getFila() + 1));
                    System.out.println("Columna: " + (r[i][j].getColumna() + 1));
                    encontrado = true;
                    break;
                }
            }
        }
        if (!encontrado) {
            System.out.println("Producto no encontrado.");
        }
        System.out.println("================================");
    }

    public obj[][] Prueba(obj[][] r) {
        r[0][0] = new obj("Manzana", 0.5, 100, 0, 0);
        r[0][1] = new obj("Banana", 0.3, 150, 0, 1);
        r[0][2] = new obj("Naranja", 0.4, 120, 0, 2);
        r[0][3] = new obj("Pera", 0.6, 80, 0, 3);
        r[0][4] = new obj("Uva", 0.2, 200, 0, 4);
        r[0][5] = new obj("Mango", 0.7, 90, 0, 5);
        r[1][0] = new obj("Piña", 0.8, 70, 1, 0);
        r[1][1] = new obj("Fresa", 0.1, 300, 1, 1);
        r[1][2] = new obj("Sandía", 1.2, 50, 1, 2);
        r[1][3] = new obj("Melón", 1.0, 60, 1, 3);
        r[1][4] = new obj("Papaya", 0.9, 65, 1, 4);
        r[1][5] = new obj("Kiwi", 0.25, 180, 1, 5);
        r[2][0] = new obj("Durazno", 0.45, 110, 2, 0);
        r[2][1] = new obj("Ciruela", 0.35, 130, 2, 1);
        r[2][2] = new obj("Cereza", 0.05, 400, 2, 2);
        r[2][3] = new obj("Guayaba", 0.55, 95, 2, 3);
        r[2][4] = new obj("Maracuyá", 0.3, 140, 2, 4);
        r[2][5] = new obj("Granada", 0.6, 85, 2, 5);
        r[3][0] = new obj("Limón", 0.2, 220, 3, 0);
        r[3][1] = new obj("Mandarina", 0.25, 210, 3, 1);
        r[3][2] = new obj("Pomelo", 0.7, 75, 3, 2);
        r[3][3] = new obj("Coco", 1.5, 40, 3, 3);
        r[3][4] = new obj("Tamarindo", 0.4, 125, 3, 4);
        r[3][5] = new obj("Lulo", 0.35, 135, 3, 5);
        r[4][0] = new obj("Aguacate", 1.0, 55, 4, 0);
        r[4][1] = new obj("Tomate", 0.3, 160, 4, 1);
        r[4][2] = new obj("Pepino", 0.5, 100, 4, 2);
        r[4][3] = new obj("Zanahoria", 0.2, 190, 4, 3);
        r[4][4] = new obj("Remolacha", 0.4, 150, 4, 4);
        r[4][5] = new obj("Apio", 0.35, 140, 4, 5);
        return r;
    }
}
