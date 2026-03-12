import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Main class that demonstrates the use of the {@link Producto} class
 * to generate a ranking of the best-selling products.
 */
public class Main {

    /**
     * Entry point of the program.
     * Creates a list of products with sample data, retrieves the Top 5
     * best-selling products, and prints the results to the console.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        System.out.println("Challenge: Top 5 Best-Selling Products");

        // Create a list of products with sample data
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Product A", 120));
        productos.add(new Producto("Product B", 85));
        productos.add(new Producto("Product C", 210));
        productos.add(new Producto("Product D", 50));
        productos.add(new Producto("Product E", 155));
        productos.add(new Producto("Product F", 92));
        productos.add(new Producto("Product G", 250));
        productos.add(new Producto("Product H", 78));

        // Retrieve the top 5 best-selling products
        List<Producto> top5Products = obtenerTop5Productos(productos);

        // Print the results to the console
        System.out.println("\nTop 5 Best-Selling Products:");
        for (Producto producto : top5Products) {
            System.out.println(producto.getNombre() + ": " + producto.getCantidadVendida());
        }
    }

    /**
     * Retrieves the top 5 best-selling products from a given list.
     *
     * <p>This method sorts the product list in descending order based on
     * the number of units sold and returns only the first 5 results.
     * If the list contains fewer than 5 elements, all available products
     * are returned.</p>
     *
     * <p>Usage example:</p>
     * <pre>
     *     List&lt;Producto&gt; products = new ArrayList&lt;&gt;();
     *     products.add(new Producto("Laptop", 300));
     *     products.add(new Producto("Mouse", 150));
     *     List&lt;Producto&gt; top5 = obtenerTop5Productos(products);
     * </pre>
     *
     * @param productos List of products to evaluate. Must not be {@code null}.
     * @return A list containing the 5 products with the highest units sold,
     *         sorted in descending order.
     */
    public static List<Producto> obtenerTop5Productos(List<Producto> productos) {
        return productos.stream()
                // Sort by units sold in descending order
                .sorted((a, b) -> b.getCantidadVendida() - a.getCantidadVendida())
                // Keep only the top 5 elements
                .limit(5)
                // Convert the stream back to a list
                .collect(Collectors.toList());
    }
}

/**
 * Represents a product with its name and total number of units sold.
 *
 * <p>This class stores the basic information of a product and is used
 * to build the best-sellers ranking.</p>
 */
class Producto {

    /** Descriptive name of the product. */
    private String nombre;

    /** Total number of units sold for this product. */
    private int cantidadVendida;

    /**
     * Constructs a product with the specified name and units sold.
     *
     * @param nombre          Name of the product. Must not be {@code null} or empty.
     * @param cantidadVendida Number of units sold. Must be greater than or equal to 0.
     */
    public Producto(String nombre, int cantidadVendida) {
        this.nombre = nombre;
        this.cantidadVendida = cantidadVendida;
    }

    /**
     * Returns the name of the product.
     *
     * @return The product name.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Returns the total number of units sold for this product.
     *
     * @return The units sold count.
     */
    public int getCantidadVendida() {
        return cantidadVendida;
    }
}
