





/**
 *
 * @author j0el97
 */



import java.util.*;


// Interfaces

interface Registrable {
    String mostrarDatos();
}

// ============================================================
// Excepciones
// ============================================================

class RutInvalidoException extends Exception {
    public RutInvalidoException(String msg) {
        super(msg);
    }
}

// ============================================================
// CLASES DE VALOR
// ============================================================

class Rut {
    private String valor;

    public Rut(String valor) throws RutInvalidoException {
        if (valor == null || !valor.matches("\\d{7,8}-[\\dkK]")) {
            throw new RutInvalidoException("Formato de RUT inválido");
        }
        this.valor = valor;
    }

    @Override
    public String toString() {
        return valor;
    }
}

class Direccion {
    private String calle;
    private int numero;
    private String ciudad;
    private String region;

    public Direccion(String calle, int numero, String ciudad, String region) {
        this.calle = calle;
        this.numero = numero;
        this.ciudad = ciudad;
        this.region = region;
    }

    @Override
    public String toString() {
        return calle + " " + numero + ", " + ciudad + ", " + region;
    }
}

// ============================================================
// PERSONAS
// ============================================================

abstract class Persona implements Registrable {
    protected String nombre;
    protected String apellido;
    protected Rut rut;
    protected Direccion direccion;

    public Persona(String nombre, String apellido, Rut rut, Direccion direccion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.rut = rut;
        this.direccion = direccion;
    }

    public String nombreCompleto() {
        return nombre + " " + apellido;
    }
}

class Empleado extends Persona {
    private String cargo;
    private double sueldo;

    public Empleado(String nombre, String apellido, Rut rut, Direccion direccion,
                    String cargo, double sueldo) {
        super(nombre, apellido, rut, direccion);
        this.cargo = cargo;
        this.sueldo = sueldo;
    }

    @Override
    public String mostrarDatos() {
        return "Empleado: " + nombreCompleto() +
               "\nRUT: " + rut +
               "\nCargo: " + cargo +
               "\nSueldo: $" + sueldo +
               "\nDirección: " + direccion;
    }
}

class Cliente extends Persona {

    public Cliente(String nombre, String apellido, Rut rut, Direccion direccion) {
        super(nombre, apellido, rut, direccion);
    }

    @Override
    public String mostrarDatos() {
        return "Cliente: " + nombreCompleto() +
               "\nRUT: " + rut +
               "\nDirección: " + direccion;
    }
}

// ============================================================
// PRODUCTOS Y ÓRDENES
// ============================================================

class Producto implements Registrable {
    private String codigo;
    private String nombre;
    private double precio;

    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String mostrarDatos() {
        return "Producto [" + codigo + "] " + nombre + " - $" + precio;
    }
}

class OrdenDeCompra implements Registrable {
    private String id;
    private Cliente cliente;
    private List<Producto> productos = new ArrayList<>();

    public OrdenDeCompra(String id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    @Override
    public String mostrarDatos() {
        double total = 0;
        StringBuilder sb = new StringBuilder();
        sb.append("Orden ").append(id).append("\nCliente: ")
          .append(cliente.nombreCompleto()).append("\n");

        for (Producto p : productos) {
            sb.append("- ").append(p.mostrarDatos()).append("\n");
            total += p.getPrecio();
        }

        sb.append("TOTAL: $").append(total);
        return sb.toString();
    }
}

// ============================================================
// GESTOR
// ============================================================

class GestorSistema {
    private List<Registrable> registros = new ArrayList<>();

    public void agregar(Registrable r) {
        registros.add(r);
    }

    public void mostrarTodo() {
        for (Registrable r : registros) {
            System.out.println("---------------------------");
            System.out.println(r.mostrarDatos());
        }
    }
}


public class SistemaSalmontt {

    static Scanner sc = new Scanner(System.in);
    static GestorSistema gestor = new GestorSistema();

    public static void main(String[] args) {

        int opcion;
        do {
            System.out.println("\n=== SISTEMA SALMONTT ===");
            System.out.println("1. Registrar Empleado");
            System.out.println("2. Registrar Cliente");
            System.out.println("3. Registrar Producto");
            System.out.println("4. Mostrar Registros");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcion) {
                    case 1 -> registrarEmpleado();
                    case 2 -> registrarCliente();
                    case 3 -> registrarProducto();
                    case 4 -> gestor.mostrarTodo();
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);

        System.out.println("Sistema finalizado.");
    }

    static Direccion leerDireccion() {
        System.out.print("Calle: ");
        String calle = sc.nextLine();
        System.out.print("Número: ");
        int numero = sc.nextInt(); sc.nextLine();
        System.out.print("Ciudad: ");
        String ciudad = sc.nextLine();
        System.out.print("Región: ");
        String region = sc.nextLine();
        return new Direccion(calle, numero, ciudad, region);
    }

    static Rut leerRut() throws RutInvalidoException {
        System.out.print("RUT (12345678-9): ");
        return new Rut(sc.nextLine());
    }

    static void registrarEmpleado() throws RutInvalidoException {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Apellido: ");
        String apellido = sc.nextLine();
        Rut rut = leerRut();
        Direccion dir = leerDireccion();
        System.out.print("Cargo: ");
        String cargo = sc.nextLine();
        System.out.print("Sueldo: ");
        double sueldo = sc.nextDouble(); sc.nextLine();

        gestor.agregar(new Empleado(nombre, apellido, rut, dir, cargo, sueldo));
        System.out.println("Empleado registrado.");
    }

    static void registrarCliente() throws RutInvalidoException {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Apellido: ");
        String apellido = sc.nextLine();
        Rut rut = leerRut();
        Direccion dir = leerDireccion();

        gestor.agregar(new Cliente(nombre, apellido, rut, dir));
        System.out.println("Cliente registrado.");
    }

    static void registrarProducto() {
        System.out.print("Código: ");
        String codigo = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Precio: ");
        double precio = sc.nextDouble(); sc.nextLine();

        gestor.agregar(new Producto(codigo, nombre, precio));
        System.out.println("Producto registrado.");
    }
}
