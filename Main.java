public class Main {
    public static void main(String[] args) {
        // Reto para el desarrollador:
        // 1. Implementar la función obtenerTop5Productos para que devuelva los 5 productos más vendidos.
        // 2. La lista de productos debe ser ordenada de mayor a menor según la cantidad vendida.
        // 3. Imprimir en consola el nombre y la cantidad vendida de cada uno de los 5 productos más vendidos.

        System.out.println("Reto: Top 5 productos más vendidos");

        // Crear una lista de productos (datos de prueba)
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Producto A", 120));
        productos.add(new Producto("Producto B", 85));
        productos.add(new Producto("Producto C", 210));
        productos.add(new Producto("Producto D", 50));
        productos.add(new Producto("Producto E", 155));
        productos.add(new Producto("Producto F", 92));
        productos.add(new Producto("Producto G", 250));
        productos.add(new Producto("Producto H", 78));

        // Obtener los 5 productos más vendidos (IMPLEMENTAR ESTA FUNCIÓN)
        List<Producto> top5Productos = obtenerTop5Productos(productos);

        // Imprimir los resultados
        System.out.println("\nTop 5 productos más vendidos:");
        for (Producto producto : top5Productos) {
            System.out.println(producto.getNombre() + ": " + producto.getCantidadVendida());
        }
    }

    public static List<Producto> obtenerTop5Productos(List<Producto> productos) {
        // TODO: Implementar la lógica para obtener los 5 productos más vendidos
        // Ordenar la lista de productos por cantidad vendida (de mayor a menor)
        // Devolver una lista con los 5 productos más vendidos
        return null; // Placeholder, cambiar por la implementación correcta
    }
}

class Producto {
    private String nombre;
    private int cantidadVendida;

    public Producto(String nombre, int cantidadVendida) {
        this.nombre = nombre;
        this.cantidadVendida = cantidadVendida;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidadVendida() {
        return cantidadVendida;
    }