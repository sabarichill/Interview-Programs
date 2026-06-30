import java.util.Scanner;
class prog17
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int sum = 0;
        int sqr = num*num;
        while(sqr>0)
        {
            int digit = sqr%10;
            sum+=digit;
            sqr/=10;
        }
        if(sum==num)
        {
            System.out.println("It is a NEON number");
        }
        else
        {
            System.out.println("It is not a NEON number");
        }
    }
}

// program to check whether a given number is a Neon number or not