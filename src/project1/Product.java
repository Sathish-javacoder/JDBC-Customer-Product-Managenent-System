package project1;

public class Product {
    int pid;
    String product_name;
    String brand;
    double price;
    int qty;
    public Product(String product_name, String brand, double price, int qty) {
        super();
        this.product_name = product_name;
        this.brand = brand;
        this.price = price;
        this.qty = qty;
    }
    public Product(int pid, String product_name, String brand, double price, int qty) {
        super();
        this.pid = pid;
        this.product_name = product_name;
        this.brand = brand;
        this.price = price;
        this.qty = qty;
    }
   
}

