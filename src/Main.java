// Definición de la clase Producto
class Producto {
    // Atributos
    String nombre;
    double precio;
    int stock;

    // Constructor para inicializar los datos
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Método para mostrar información del producto
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + stock + " unidades");
    }

    // Calcula el valor total del inventario del producto
    public double calcularValorInventario() {
        return precio * stock;
    }

    // Aplica descuento modificando el precio
    public void aplicarDescuento(double porcentaje) {
        double descuento = precio * (porcentaje / 100);
        this.precio = precio - descuento;
    }

    // Verifica si hay disponibilidad
    public boolean hayDisponibilidad() {
        return stock > 0;
    }
}

// Clase principal
public class Main {
    public static void main(String[] args) {
        // Creación de 3 productos directamente
        Producto prod1 = new Producto("Cuaderno Profesional", 45.50, 20);
        Producto prod2 = new Producto("Lápiz HB", 8.75, 0);
        Producto prod3 = new Producto("Mochila Escolar", 320.00, 12);

        // ---------------- PRODUCTO 1 ----------------
        System.out.println("=== PRODUCTO 1 ===");
        System.out.println("--- Antes de descuento ---");
        prod1.mostrarInfo();
        System.out.println("Valor inventario: $" + prod1.calcularValorInventario());
        // Verificar disponibilidad
        if (prod1.hayDisponibilidad()) {
            System.out.println("Estado: Disponible");
        } else {
            System.out.println("Estado: Sin existencias ");
        }

        // Aplicar descuento
        prod1.aplicarDescuento(15);
        System.out.println("--- Después de descuento del 15% ---");
        prod1.mostrarInfo();
        System.out.println("Valor inventario actualizado: $" + prod1.calcularValorInventario());
        System.out.println();

        // ---------------- PRODUCTO 2 ----------------
        System.out.println("=== PRODUCTO 2 ===");
        System.out.println("--- Antes de descuento ---");
        prod2.mostrarInfo();
        System.out.println("Valor inventario: $" + prod2.calcularValorInventario());
        if (prod2.hayDisponibilidad()) {
            System.out.println("Estado: Disponible");
        } else {
            System.out.println("Estado: Sin existencias");
        }

        prod2.aplicarDescuento(10);
        System.out.println("--- Después de descuento del 10% ---");
        prod2.mostrarInfo();
        System.out.println();

        // ---------------- PRODUCTO 3 ----------------
        System.out.println("=== PRODUCTO 3 ===");
        System.out.println("--- Antes de descuento ---");
        prod3.mostrarInfo();
        System.out.println("Valor inventario: $" + prod3.calcularValorInventario());
        if (prod3.hayDisponibilidad()) {
            System.out.println("Estado: Disponible");
        } else {
            System.out.println("Estado: Sin existencias ");
        }

        prod3.aplicarDescuento(20);
        System.out.println("--- Después de descuento del 20% ---");
        prod3.mostrarInfo();
        System.out.println("Valor inventario actualizado: $" + prod3.calcularValorInventario());
    }
}