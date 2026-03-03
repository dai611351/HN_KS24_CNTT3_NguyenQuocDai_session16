import java.util.*;

public class Main {

    public static void main(String[] args) {

        ProductRepository repository = new ProductRepository();

        repository.add(new ElectronicPro    duct("E01", "Laptop", 20000000, 24));
        repository.add(new ElectronicProduct("E02", "Headphone", 2000000, 6));
        repository.add(new FoodProduct("F01", "Bread", 20000, 10));
        repository.add(new FoodProduct("F02", "Milk", 30000, 5));

        System.out.println("===== PRODUCT LIST =====");

        for (Product product : repository.findAll()) {

            product.displayInfo();
            System.out.println("Final Price: " + product.calculateFinalPrice());
            System.out.println("-------------------");
        }

        System.out.println("===== FIND E01 =====");

        Product foundProduct = repository.findById("E01");
if (foundProduct != null) {
            foundProduct.displayInfo();
            System.out.println("Final Price: " + foundProduct.calculateFinalPrice());
        } else {
            System.out.println("Product not found!");
        }

        System.out.println("===== SORT BY PRICE ASC =====");

        List<Product> sortedList = new ArrayList<>(repository.findAll());

        Collections.sort(sortedList, new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                return Double.compare(p1.getPrice(), p2.getPrice());
            }
        });

        for (Product product : sortedList) {
            System.out.println(product.getId() + " - " + product.getPrice());
        }

        //  Thống kê
        System.out.println("===== STATISTICS =====");

        Map<String, Integer> statistics = repository.countByType();

        for (Map.Entry<String, Integer> entry : statistics.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}