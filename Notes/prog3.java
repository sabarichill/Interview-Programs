class  demo {
    demo(int a){
            System.out.println("Hello World from demo");
        
    }
}

class demo2 extends demo{
    demo2(boolean a){
        super(6);
        System.out.println("Hello World from demo2");
    }
}

public class prog3 {
    public static void main(String[] args) {
        demo2 d = new demo2(true);
        
    }
}