package project1;

import java.sql.SQLException;
import java.util.Scanner;

public class AdminMenu {

    public static void show() throws SQLException {

        Scanner sc = new Scanner(System.in);
        ProductDAO pd = new ProductDAO();

        while (true) {
            System.out.println("\n------ ADMIN MENU ------");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Logout");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter Product Name: ");
                    String name = sc.next();

                    System.out.print("Enter Brand: ");
                    String brand = sc.next();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    pd.addProduct(new Product(name, brand, price, qty));
                    break;

                case 2:
                    pd.viewProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID to update: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Price: ");
                    double newPrice = sc.nextDouble();

                    pd.updateProduct(id, newPrice);
                    break;

                case 4:
                    System.out.print("Enter Product ID to delete: ");
                    pd.deleteProduct(sc.nextInt());
                    break;

                case 5:
                    System.out.println("Logged out successfully.");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
