

public class prog2 {

    public void display() {
        // non static context
        System.out.println("Display method from non static method");
    }

    public static void main(String[] args) {
       // static context
       prog2 obj = new prog2();
       obj.test();
    }

    public void test() {
        // non static context
        this.display();  // by using this keyword we are calling non static method
    }
}
