class movie{
    public void display(){
        System.out.println("CM");
    }
}

class vijay extends movie{
    public void display(){
        System.out.println("joseph");
    }

    public void msg(){
        super.display();
        display();
        System.out.println("Vijay");
    }
}

public class prog4 {
    public static void main(String[] args) {
        vijay v1 = new vijay();
        v1.msg();
    }
    
}
