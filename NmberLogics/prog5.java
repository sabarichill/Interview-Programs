
public class prog5 {
    public static void main(String[] args) {

        int num = 82345;
        int num1 = num;
        int last = num % 10;
        int sum = 0;
        num = num/10;

        while(num > 9){
            int mid = num % 10;
            num = num / 10;
            sum+=mid;
        }
       
        System.out.println("first digit "+num1+" : "+num);
        System.out.println("last digit "+num1+" : "+last);

        System.out.println("Sum of middle digits : "+sum);

    }
    
}
