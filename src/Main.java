
import Herencia.Cliente;
import Mercancia.Producto;
import Comprar.Compra;
import Comprar.LineaCompra;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Main {
    static void menu() {
        System.out.println("---- MENÚ ----");
        System.out.println("1. Registrar usuario");
        System.out.println("2. Iniciar sesión (login)");
        System.out.println("3. Agregar producto");
        System.out.println("4. Desagregar producto");
        System.out.println("5. Listar productos");
        System.out.println("6. Registrar compra");
        System.out.println("7. Salir");
        System.out.print("Opción: ");
    }

    public static void main(String[] args) {
        ArrayList<Cliente> clientes = new ArrayList<>();
        ArrayList<Producto> productos = new ArrayList<>();
        ArrayList<Compra> compras   = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        Cliente usuarioActual = null;

        while (!salir) {
            menu();
            int opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {

                case 1:
                    // Registrar usuario
                    System.out.println("== Registrar usuario ==");
                    System.out.print("ID: ");
                    long idU = Long.parseLong(sc.nextLine());
                    System.out.print("Nombre: ");
                    String nom = sc.nextLine();
                    System.out.print("Email (login): ");
                    String email = sc.nextLine();
                    System.out.print("Password: ");
                    String pass = sc.nextLine();
                    System.out.print("Dirección: ");
                    String dir = sc.nextLine();
                    System.out.print("Teléfono: ");
                    String tel = sc.nextLine();
                    Cliente nuevo = new Cliente(nom, idU, email, pass, "CLIENTE", new Date(), "ACTIVO", dir, tel, "N/A");
                    clientes.add(nuevo);
                    System.out.println("Usuario registrado.");
                    break;

                case 2:
                    // Login
                    System.out.println("== Iniciar sesión ==");
                    System.out.print("Email: ");
                    String e = sc.nextLine();
                    System.out.print("Password: ");
                    String p = sc.nextLine();
                    Cliente encontrado = null;
                    for (Cliente c : clientes) {
                        if (c.getEmail().equalsIgnoreCase(e) && c.getPasswordHash().equals(p)) {
                            encontrado = c;
                            break;
                        }
                    }
                    if (encontrado == null) System.out.println("Credenciales inválidas.");
                    else {
                        usuarioActual = encontrado;
                        System.out.println("Bienvenido, " + usuarioActual.getNombre());
                    }
                    break;

                case 3:
                    // Agregar producto
                    System.out.println("== Agregar producto ==");
                    System.out.print("ID: ");
                    long idP = Long.parseLong(sc.nextLine());
                    System.out.print("Nombre: ");
                    String nombreP = sc.nextLine();
                    System.out.print("Descripción: ");
                    String desc = sc.nextLine();
                    System.out.print("Precio: ");
                    float precio = Float.parseFloat(sc.nextLine());
                    System.out.print("Stock: ");
                    int stock = Integer.parseInt(sc.nextLine());
                    productos.add(new Producto(idP, nombreP, desc, precio, stock, new Date()));
                    System.out.println("Producto agregado.");
                    break;

                case 4:
                    // Desagregar (eliminar) producto
                    System.out.println("== Desagregar producto ==");
                    System.out.print("ID a eliminar: ");
                    long idDel = Long.parseLong(sc.nextLine());
                    Producto paraEliminar = null;
                    for (Producto pdt : productos) {
                        if (pdt.getId() == idDel) { paraEliminar = pdt; break; }
                    }
                    if (paraEliminar == null) System.out.println("No existe ese producto.");
                    else {
                        productos.remove(paraEliminar);
                        System.out.println("Producto eliminado.");
                    }
                    break;

                case 5:
                    // Listar productos
                    System.out.println("== Productos ==");
                    if (productos.isEmpty()) System.out.println("(sin productos)");
                    for (Producto pdt : productos) {
                        System.out.printf("ID:%d | %s | $%.2f | stock:%d%n",
                                pdt.getId(), pdt.getNombre(), pdt.getPrecio(), pdt.getStock());
                    }
                    break;

                case 6:
                    // Registrar compra (usuario logueado)
                    if (usuarioActual == null) {
                        System.out.println("Debe iniciar sesión primero.");
                        break;
                    }
                    System.out.println("== Registrar compra ==");
                    long nuevoIdCompra = compras.size() + 1L;
                    Compra compra = new Compra(nuevoIdCompra, new Date(), 0f, "PENDIENTE");
                    compra.setCliente(usuarioActual);
                    ArrayList<LineaCompra> lineas = new ArrayList<>();
                    float total = 0f;

                    while (true) {
                        System.out.print("ID producto (0 para terminar): ");
                        long idSel = Long.parseLong(sc.nextLine());
                        if (idSel == 0L) break;

                        Producto prod = null;
                        for (Producto pdt : productos) if (pdt.getId() == idSel) { prod = pdt; break; }
                        if (prod == null) { System.out.println("No existe."); continue; }

                        System.out.print("Cantidad: ");
                        int cant = Integer.parseInt(sc.nextLine());
                        if (cant <= 0 || cant > prod.getStock()) {
                            System.out.println("Cantidad inválida o sin stock.");
                            continue;
                        }

                        float sub = prod.getPrecio() * cant;
                        LineaCompra lc = new LineaCompra(cant, prod.getPrecio(), sub);
                        lc.setProducto(prod);
                        lc.setCompra(compra);
                        lineas.add(lc);

                        prod.setStock(prod.getStock() - cant);
                        total += sub;
                        System.out.printf("Añadido: %s x%d = $%.2f | parcial $%.2f%n",
                                prod.getNombre(), cant, sub, total);
                    }

                    if (lineas.isEmpty()) {
                        System.out.println("Compra vacía. No se guardó.");
                        break;
                    }
                    compra.setLineas(lineas);
                    compra.setTotal(total);
                    compra.setEstado("PAGADA");
                    compras.add(compra);

                    // guardar en historial del cliente si usas la lista interna
                    if (usuarioActual.getCompras() != null) {
                        usuarioActual.getCompras().add(compra);
                    }

                    System.out.printf("Compra #%d registrada. TOTAL: $%.2f%n",
                            compra.getId(), compra.getTotal());
                    break;

                case 7:
                    // Salir
                    salir = true;
                    System.out.println("¡Adiós!");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }
}
