import java.util.Scanner;
class prog28
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int sum1 = 0, sum2 = 0;
        int lastDigit = num%10;
        num/=10;
        while(num>9){  
            int digit = num%10;        
            sum2+=digit;
            num/=10;
        }
        sum1 = num+lastDigit;  
        if(sum1==sum2)
        {
            System.out.println("given number is Xylem");
        }
        else
        {
            System.out.println("given number is phloem");
        }
    }
}

// program to check whether the given number is xylem or phloem