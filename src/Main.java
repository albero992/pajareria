import java.util.*;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Cliente> clientes = new ArrayList<>();
    static ArrayList<Pajaro> pajaros = new ArrayList<>();
    static ArrayList<Venta> ventas = new ArrayList<>();

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Gestión de clientes");
            System.out.println("2. Gestión de pájaros");
            System.out.println("3. Realizar venta");
            System.out.println("4. Mostrar ventas");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();
            switch (opcion) {
                case 1 -> menuClientes();
                case 2 -> menuPajaros();
                case 3 -> realizarVenta();
                case 4 -> mostrarVentas();
                case 5 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 5);
    }

    static void menuClientes() {
        int op;
        do {
            System.out.println("\n--- Gestión de clientes ---");
            System.out.println("1. Alta");
            System.out.println("2. Baja");
            System.out.println("3. Modificación");
            System.out.println("4. Búsqueda por DNI");
            System.out.println("5. Listado");
            System.out.println("6. Volver");
            System.out.print("Opción: ");
            op = scanner.nextInt();
            scanner.nextLine();
            switch (op) {
                case 1 -> altaCliente();
                case 2 -> bajaCliente();
                case 3 -> modificarCliente();
                case 4 -> buscarCliente();
                case 5 -> listarClientes();
            }
        } while (op != 6);
    }

    static void altaCliente() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("DNI: ");
        String dni = scanner.nextLine();
        System.out.print("Teléfono: ");
        String tel = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        clientes.add(new Cliente(nombre, dni, tel, email));
    }

    static void bajaCliente() {
        System.out.print("DNI del cliente a eliminar: ");
        String dni = scanner.nextLine();
        clientes.removeIf(c -> c.getDni().equalsIgnoreCase(dni));
    }

    static void modificarCliente() {
        System.out.print("DNI del cliente a modificar: ");
        String dni = scanner.nextLine();
        for (Cliente c : clientes) {
            if (c.getDni().equalsIgnoreCase(dni)) {
                System.out.print("Nuevo nombre: ");
                c.setNombre(scanner.nextLine());
                System.out.print("Nuevo teléfono: ");
                c.setTelefono(scanner.nextLine());
                System.out.print("Nuevo email: ");
                c.setEmail(scanner.nextLine());
                return;
            }
        }
        System.out.println("Cliente no encontrado.");
    }

    static void buscarCliente() {
        System.out.print("DNI: ");
        String dni = scanner.nextLine();
        for (Cliente c : clientes) {
            if (c.getDni().equalsIgnoreCase(dni)) {
                System.out.println(c);
                return;
            }
        }
        System.out.println("Cliente no encontrado.");
    }

    static void listarClientes() {
        for (Cliente c : clientes) {
            System.out.println(c);
        }
    }

    static void menuPajaros() {
        int op;
        do {
            System.out.println("\n--- Gestión de pájaros ---");
            System.out.println("1. Alta");
            System.out.println("2. Listado");
            System.out.println("3. Búsqueda por especie");
            System.out.println("4. Volver");
            System.out.print("Opción: ");
            op = scanner.nextInt();
            scanner.nextLine();
            switch (op) {
                case 1 -> altaPajaro();
                case 2 -> listarPajaros();
                case 3 -> buscarPajaro();
            }
        } while (op != 4);
    }

    static void altaPajaro() {
        System.out.print("Especie: ");
        String especie = scanner.nextLine();
        System.out.print("Color: ");
        String color = scanner.nextLine();
        System.out.print("Precio: ");
        double precio = scanner.nextDouble();
        System.out.print("Stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine();
        pajaros.add(new Pajaro(especie, color, precio, stock));
    }

    static void listarPajaros() {
        for (Pajaro p : pajaros) {
            System.out.println(p);
        }
    }

    static void buscarPajaro() {
        System.out.print("Especie: ");
        String especie = scanner.nextLine();
        for (Pajaro p : pajaros) {
            if (p.getEspecie().equalsIgnoreCase(especie)) {
                System.out.println(p);
                return;
            }
        }
        System.out.println("No encontrado.");
    }

    static void realizarVenta() {
        System.out.print("DNI del cliente: ");
        String dni = scanner.nextLine();
        Cliente cliente = null;
        for (Cliente c : clientes) {
            if (c.getDni().equalsIgnoreCase(dni)) {
                cliente = c;
                break;
            }
        }
        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        System.out.print("Fecha (dd/mm/aaaa): ");
        String fecha = scanner.nextLine();
        Venta venta = new Venta(cliente, fecha);

        while (true) {
            listarPajaros();
            System.out.print("Especie a añadir (o 'fin'): ");
            String especie = scanner.nextLine();
            if (especie.equalsIgnoreCase("fin")) break;

            for (Pajaro p : pajaros) {
                if (p.getEspecie().equalsIgnoreCase(especie) && p.getStock() > 0) {
                    venta.añadirPajaro(p);
                    p.setStock(p.getStock() - 1);
                    break;
                }
            }
        }

        ventas.add(venta);
        System.out.println("Venta realizada. Total: " + venta.calcularTotal() + "€");
    }

    static void mostrarVentas() {
        for (Venta v : ventas) {
            System.out.println(v);
        }
    }
}