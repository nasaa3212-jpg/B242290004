import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Product {
    private String name;
    private String category;
    private int price;

    public Product(String name, String category, int price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getPrice() { return price; }

    public String toString() {
        return name + " (" + price + ")";
    }
}

public class ProductAnalyzer {

    public static Map<String, List<Product>> analyze(List<Product> products) {
        return products.stream()
                .filter(p -> p.getPrice() > 1000)
                .sorted(Comparator.comparing(Product::getCategory)
                        .thenComparing(Comparator.comparing(Product::getPrice).reversed()))
                .collect(Collectors.groupingBy(Product::getCategory));
    }

    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Gutal", "Huvtsas", 1500),
                new Product("Tsamts", "Huvtsas", 1200),
                new Product("Malgai", "Huvtsas", 800)
        );

        Map<String, List<Product>> result = analyze(products);

        for (Map.Entry<String, List<Product>> entry : result.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}