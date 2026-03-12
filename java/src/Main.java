import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ProductManager manager = new ProductManager();

        while (true) {

            System.out.println("========= PRODUCT MANAGEMENT SYSTEM =========");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật số lượng theo ID");
            System.out.println("4. Xóa sản phẩm đã hết hàng");
            System.out.println("5. Thoát chương trình");
            System.out.println("=============================================");
            System.out.print("Chọn chức năng: ");

            int choice = scanner.nextInt();

            try {

                switch (choice) {

                    case 1:
                        System.out.print("ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Price: ");
                        double price = scanner.nextDouble();

                        System.out.print("Quantity: ");
                        int quantity = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Category: ");
                        String category = scanner.nextLine();

                        Product p = new Product(id, name, price, quantity, category);
                        manager.addProduct(p);

                        System.out.println("Thêm sản phẩm thành công");
                        break;

                    case 2:
                        manager.displayProducts();
                        break;

                    case 3:
                        System.out.print("Nhập ID cần cập nhật: ");
                        int updateId = scanner.nextInt();

                        System.out.print("Nhập số lượng mới: ");
                        int newQty = scanner.nextInt();

                        manager.updateQuantity(updateId, newQty);
                        System.out.println("Cập nhật thành công");
                        break;

                    case 4:
                        manager.deleteOutOfStock();
                        System.out.println("Đã xóa sản phẩm hết hàng");
                        break;

                    case 5:
                        System.out.println("Thoát chương trình...");
                        return;

                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                }

            } catch (InvalidProductException e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }
}