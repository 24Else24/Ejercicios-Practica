import java.util.Scanner;

public class metodos {
    Scanner sc = new Scanner(System.in);

    public obj[][] llenarInventario(obj[][] r) {
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r[i].length; j++) {
                obj o = new obj();
                System.out.println("Ingrese el nombre del producto: ");
                o.setNombre(sc.nextLine());
                System.out.println("Ingrese el peso del producto: ");
                o.setPeso(sc.nextDouble());
                sc.nextLine();
                boolean b = true;
                while (b) {
                    System.out.println("Ingrese la categoria del producto: ");
                    System.out.println("1. Bebidas");
                    System.out.println("2. Mecato");
                    System.out.println("3. Limpieza");
                    System.out.println("4. Frutas y verduras");
                    System.out.println("5. Lacteos");
                    int categoria = sc.nextInt();
                    sc.nextLine();
                    if (categoria < 1 || categoria > 5) {
                        System.out.println("Categoria invalida. Ingrese un valor entre 1 y 5.");
                    } else {
                        System.out.println("Categoria ingresada correctamente.");
                        o.setCategoria(categoria);
                        b = false;
                    }
                }
                r[i][j] = o;
            }
        }
        return r;
    }

    public void MostrarInventario(obj[][] r) {
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r[i].length; j++) {
                System.out.println("===============================");
                System.out.println("Nombre: " + r[i][j].getNombre());
                System.out.println("Peso: " + r[i][j].getPeso());
                switch (r[i][j].getCategoria()) {
                    case 1:
                        System.out.println("Categoria: Bebidas");
                        break;
                    case 2:
                        System.out.println("Categoria: Mecato");
                        break;
                    case 3:
                        System.out.println("Categoria: Limpieza");
                        break;
                    case 4:
                        System.out.println("Categoria: Frutas y Verduras");
                        break;
                    case 5:
                        System.out.println("Categoria: Lacteos");
                        break;
                    default:
                        break;
                }
            }
        }
    }

    public void MostrarCategoria(obj[][] r) {

        int cb = 0, cm = 0, cl = 0, cfv = 0, clac = 0;

        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r[i].length; j++) {
                switch (r[i][j].getCategoria()) {
                    case 1:
                        cb++;
                        break;
                    case 2:
                        cm++;
                        break;
                    case 3:
                        cl++;
                        break;
                    case 4:
                        cfv++;
                        break;
                    case 5:
                        clac++;
                        break;
                }
            }
        }

        obj[] canb = new obj[cb];
        obj[] canm = new obj[cm];
        obj[] canl = new obj[cl];
        obj[] canfv = new obj[cfv];
        obj[] canlac = new obj[clac];

        int ib = 0, im = 0, il = 0, ifv = 0, ilac = 0;

        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r[i].length; j++) {
                switch (r[i][j].getCategoria()) {
                    case 1:
                        canb[ib++] = r[i][j];
                        break;
                    case 2:
                        canm[im++] = r[i][j];
                        break;
                    case 3:
                        canl[il++] = r[i][j];
                        break;
                    case 4:
                        canfv[ifv++] = r[i][j];
                        break;
                    case 5:
                        canlac[ilac++] = r[i][j];
                        break;
                }
            }
        }

        System.out.println("===============================");
        System.out.println("Productos de la categoria Bebidas:");
        for (int i = 0; i < canb.length; i++) {
            System.out.println("--------------------------------");
            System.out.println("Nombre: " + canb[i].getNombre());
            System.out.println("Peso: " + canb[i].getPeso());
        }

        System.out.println("===============================");
        System.out.println("Productos de la categoria Mecato:");
        for (int i = 0; i < canm.length; i++) {
            System.out.println("--------------------------------");
            System.out.println("Nombre: " + canm[i].getNombre());
            System.out.println("Peso: " + canm[i].getPeso());
        }

        System.out.println("===============================");
        System.out.println("Productos de la categoria Limpieza:");
        for (int i = 0; i < canl.length; i++) {
            System.out.println("--------------------------------");
            System.out.println("Nombre: " + canl[i].getNombre());
            System.out.println("Peso: " + canl[i].getPeso());
        }

        System.out.println("===============================");
        System.out.println("Productos de la categoria Frutas y Verduras:");
        for (int i = 0; i < canfv.length; i++) {
            System.out.println("--------------------------------");
            System.out.println("Nombre: " + canfv[i].getNombre());
            System.out.println("Peso: " + canfv[i].getPeso());
        }

        System.out.println("===============================");
        System.out.println("Productos de la categoria Lacteos:");
        for (int i = 0; i < canlac.length; i++) {
            System.out.println("--------------------------------");
            System.out.println("Nombre: " + canlac[i].getNombre());
            System.out.println("Peso: " + canlac[i].getPeso());
        }

    }
}
