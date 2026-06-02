package oops;

class Mobile {
    String brand;
    int price;

    
    Mobile() {
        this("Samsung");  
        System.out.println("Default Mobile");
    }

    
    Mobile(String brand) {
        this(brand, 20000);   // calling next constructor
        System.out.println("Brand Constructor: " + brand);
    }

    Mobile(String brand, int price) {
        this.brand = brand;
        this.price = price;
        System.out.println("Full Constructor: " + brand + ", " + price);
    }

   
}

public class prac4_day1_constructor_chaining {
    public static void main(String[] args) {
    	 Mobile m = new Mobile();
        
        

        
    }
}