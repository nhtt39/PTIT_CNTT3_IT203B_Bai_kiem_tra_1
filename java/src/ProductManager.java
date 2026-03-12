import java.util.*;
import java.util.stream.*;

public class ProductManager {

    private ArrayList<Product> products = new ArrayList<>();

    // CREATE
    public void addProduct(Product product) throws InvalidProductException {

        boolean exists = products.stream()
                .anyMatch(p -> p.getId() == product.getId());

        if (exists) {
            throw new InvalidProductException("ID đã tồn tại");
        }

        products.add(product);
    }

    // READ
    public void displayProducts() {

        if (products.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }

        System.out.printf("%-5s %-15s %-10s %-10s %-15s\n",
                "ID", "Name", "Price", "Quantity", "Category");

        products.forEach(p ->
                System.out.printf("%-5d %-15s %-10.2f %-10d %-15s\n",
                        p.getId(),
                        p.getName(),
                        p.getPrice(),
                        p.getQuantity(),
                        p.getCategory())
        );
    }

    // UPDATE
    public void updateQuantity(int id, int newQuantity) throws InvalidProductException {

        Optional<Product> productOpt = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();

        if (productOpt.isPresent()) {
            productOpt.get().setQuantity(newQuantity);
        } else {
            throw new InvalidProductException("Không tìm thấy sản phẩm");
        }
    }

    // DELETE
    public void deleteOutOfStock() {
        products.removeIf(p -> p.getQuantity() == 0);
    }
}