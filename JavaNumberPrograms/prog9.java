import java.util.Scanner;
class prog9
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
            sum+=digit;
            prod*=digit;
            num=num/10;
        }
        System.out.println("Sum : "+sum);
        System.out.println("Product : "+prod);
    }
}

// program to find sum and product of all the digits present in a given number
