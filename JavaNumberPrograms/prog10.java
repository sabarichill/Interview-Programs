import java.util.Scanner;
class prog10
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int sum=0,prod=1;
        while(num>0)
        {
            int digit=num%10;
            num=num/10;
            sum+=digit;
            prod*=digit;
        }
        if(sum==prod)
        {
            System.out.println("The number is a SPY number"); 
        }
        else
        {
            System.out.println("The number is not a SPY number");
        }

    }
}

// program to check whether a number is spy number or not
