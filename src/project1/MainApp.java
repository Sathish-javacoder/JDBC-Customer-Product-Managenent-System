package project1;

import java.sql.SQLException;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) throws Exception {
             Scanner sc = new Scanner(System.in);
            LoginDAO login = new LoginDAO();
            while (true) {
                System.out.println("\n1.Admin Login  2.Customer Login  3.Exit");
                int ch = sc.nextInt();

                if (ch == 1) {
                    if (login.adminLogin(sc.next(), sc.next()))
                        AdminMenu.show();
                    else
                        System.out.println("Invalid Admin Login");
                }
                else if (ch == 2) {
                    if (login.customerLogin(sc.next(), sc.next()))
                        CustomerMenu.show();
                    else
                        System.out.println("Invalid Customer Login");
                }
                else {
                    System.exit(0);
                }
            }

    }

}
