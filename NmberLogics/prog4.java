
public class prog4 {
    public static void main(String[] args) {
        int i = 149;
        int i1 = i;

        i = i%10;
        System.out.println("last digit of "+i1+": "+i);
        System.out.println();

        int num = 82345;
        int num1 = num;
        int last = num % 9;

        while(num > 10){
            num = num / 10;
        }
       
        System.out.println("first digit "+num1+":"+num);
        System.out.println("last digit "+num1+":"+last);

    }
    
}
