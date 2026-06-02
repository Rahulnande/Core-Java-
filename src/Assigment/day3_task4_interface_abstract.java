package Assigment;



interface Discount {
    void applyDiscount(double price);
}

abstract class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println("Product: " + name);
        System.out.println("Price: " + price);
    }

    abstract void category();
}

class Electronics extends Product implements Discount {

    Electronics(String name, double price) {
        super(name, price);
    }

    void category() {
        System.out.println("Category: Electronics");
    }

    public void applyDiscount(double price) {
        double totalPrice = price - (price * 0.10);
        System.out.println("Price after 10% discount: " + totalPrice);
    }
}

public class day3_task4_interface_abstract {
    public static void main(String[] args) {

        
        Product p = new Electronics("Mobile", 12000);

        p.display();
        p.category();

        
        Discount d = (Discount) p;
        d.applyDiscount(12000);
    }
}