

public class prog1 {
    String brand;
    String color;
    double price;

    prog1(String brand, String color, double price) {
        // non static context
        this.brand = brand;
        this.color = color;
        this.price = price;
    }

    public static void main(String[] args) {
        prog1 obj = new prog1("BMW", "Black", 1000000);
       System.out.println(obj.brand);
       System.out.println(obj.color);
       System.out.println(obj.price);
       
    }
}
