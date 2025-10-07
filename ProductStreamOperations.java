import java.util.*;
import java.util.stream.*;

class Product {
    private String name;
    private double price;
    private String category;

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }

    @Override
    public String toString() {
        return name + " (" + category + ") - ₹" + price;
    }
}

public class ProductStreamOperations {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Laptop", 70000, "Electronics"),
            new Product("Smartphone", 40000, "Electronics"),
            new Product("Shirt", 1500, "Clothing"),
            new Product("Jeans", 2500, "Clothing"),
            new Product("Mixer", 3500, "Appliances"),
            new Product("Refrigerator", 25000, "Appliances")
        );

        // 1. Group products by category
        Map<String, List<Product>> groupedByCategory =
                products.stream().collect(Collectors.groupingBy(Product::getCategory));
        System.out.println("Grouped by Category:");
        groupedByCategory.forEach((category, list) -> {
            System.out.println(category + ": " + list);
        });

        // 2. Find most expensive product in each category
        System.out.println("\nMost Expensive Product in Each Category:");
        Map<String, Optional<Product>> maxByCategory =
                products.stream().collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.maxBy(Comparator.comparingDouble(Product::getPrice))
                ));
        maxByCategory.forEach((category, product) -> {
            System.out.println(category + " -> " + product.get().getName() + " ₹" + product.get().getPrice());
        });

        // 3. Calculate average price of all products
        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(Product::getPrice));
        System.out.println("\nAverage Price of All Products: ₹" + avgPrice);
    }
}
