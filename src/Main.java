import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static void agregarVehiculo(ArrayList<vehiculo> inventario, vehiculo v) {
        inventario.add(v);
    }

    static void listarInventario(ArrayList<vehiculo> inventario) {
        for (int i = 0; i < inventario.size(); i++) {
            System.out.println(inventario.get(i));
            System.out.println(inventario.get(i).mostrarficha());
            System.out.println("Precio final: " + inventario.get(i).CalcularPrecioFinal());
            System.out.println("---------------------");
        }
    }

    static double calcularValorTotalInventario(ArrayList<vehiculo> inventario) {
        double total = 0;
        for (int i = 0; i < inventario.size(); i++) {
            total = total + inventario.get(i).CalcularPrecioFinal();
        }
        return total;
    }

    static vehiculo buscarPorPlaca(ArrayList<vehiculo> inventario, String placa) {
        for (int i = 0; i < inventario.size(); i++) {
            if (inventario.get(i).getPlaca().equals(placa)) {
                return inventario.get(i);
            }
        }
        return null;
    }

    public static void main(String[] args) {

        ArrayList<vehiculo> inventario = new ArrayList<vehiculo>();
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("1. agregar auto");
            System.out.println("2. agregar moto");
            System.out.println("3. agregar camion");
            System.out.println("4. listar");
            System.out.println("5. valor total");
            System.out.println("6. buscar placa");
            System.out.println("0. salir");
            op = Integer.parseInt(sc.nextLine());

            if (op == 1) {
                System.out.println("placa");
                String placa = sc.nextLine();
                System.out.println("marca");
                String marca = sc.nextLine();
                System.out.println("modelo");
                String modelo = sc.nextLine();
                System.out.println("año");
                int anio = Integer.parseInt(sc.nextLine());
                System.out.println("precio");
                double precio = Double.parseDouble(sc.nextLine());
                System.out.println("puertas");
                int puertas = Integer.parseInt(sc.nextLine());
                System.out.println("combustible");
                String comb = sc.nextLine();
                automovil a = new automovil(placa, marca, modelo, anio, precio, puertas, comb);
                agregarVehiculo(inventario, a);
            }

            if (op == 2) {
                System.out.println("placa");
                String placa = sc.nextLine();
                System.out.println("marca");
                String marca = sc.nextLine();
                System.out.println("modelo");
                String modelo = sc.nextLine();
                System.out.println("año");
                int anio = Integer.parseInt(sc.nextLine());
                System.out.println("precio");
                double precio = Double.parseDouble(sc.nextLine());
                System.out.println("cilindraje");
                int cc = Integer.parseInt(sc.nextLine());
                motocicleta m = new motocicleta(placa, marca, modelo, anio, precio, cc);
                agregarVehiculo(inventario, m);
            }

            if (op == 3) {
                System.out.println("placa");
                String placa = sc.nextLine();
                System.out.println("marca");
                String marca = sc.nextLine();
                System.out.println("modelo");
                String modelo = sc.nextLine();
                System.out.println("año");
                int anio = Integer.parseInt(sc.nextLine());
                System.out.println("precio");
                double precio = Double.parseDouble(sc.nextLine());
                System.out.println("capacidad carga");
                double cap = Double.parseDouble(sc.nextLine());
                camioncarga c = new camioncarga(placa, marca, modelo, anio, precio, cap);
                agregarVehiculo(inventario, c);
            }

            if (op == 4) {
                listarInventario(inventario);
            }

            if (op == 5) {
                System.out.println("total: " + calcularValorTotalInventario(inventario));
            }

            if (op == 6) {
                System.out.println("placa a buscar");
                String p = sc.nextLine();
                vehiculo v = buscarPorPlaca(inventario, p);
                if (v == null) {
                    System.out.println("no existe");
                } else {
                    System.out.println(v);
                }
            }

        } while (op != 0);

        System.out.println("chao");
    }
}