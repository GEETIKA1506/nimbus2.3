import java.util.*;
import java.util.stream.*;

public class PartC_ProductStream {

    static class Product {
        String name;
        String category;
        double price;

        Product(String name, String category, double price) {
            this.name = name;
            this.category = category;
            this.price = price;
        }

        @Override
        public String toString() {
            return name + " - " + category + " ($" + price + ")";
        }
    }

    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Laptop", "Electronics", 1200),
                new Product("Chair", "Furniture", 150),
                new Product("Phone", "Electronics", 800),
                new Product("Desk", "Furniture", 300)
        );

        System.out.println("Electronics products with price < 1000, sorted by price:");
        products.stream()
                .filter(p -> p.category.equals("Electronics") && p.price < 1000)
                .sorted(Comparator.comparingDouble(p -> p.price))
                .forEach(System.out::println);
    }
}
