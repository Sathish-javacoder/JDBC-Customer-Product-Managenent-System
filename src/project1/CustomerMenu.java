package project1;

import java.sql.SQLException;
import java.util.Scanner;

public class CustomerMenu {

    public static void show() throws SQLException {

        Scanner sc = new Scanner(System.in);
        ProductDAO pdo = new ProductDAO();

        while (true) {
            System.out.println("\n------ CUSTOMER MENU ------");
            System.out.println("1. View Products");
            System.out.println("2. Buy Product");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    pdo.viewProducts();
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    int pid = sc.nextInt();

                    System.out.print("Enter Quantity to buy: ");
                    int qty = sc.nextInt();

                    pdo.buyproduct(pid, qty);
                    break;

                case 3:
                    System.out.println("Thank you for shopping!");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
