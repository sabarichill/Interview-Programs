import java.util.Scanner;
class prog19
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int res = sc.nextInt();
        int num=res;
        int n = 0;
        while(num>0)
        {
            int digit = num%10;
            n = n * 10 + digit;  // formula to reverse a number
            num /= 10;
        }
        if(n==res)
        {
            System.out.println("The number is palindrome");
        }
        else
        {
            System.out.println("The number is not palindrome ");
        }
    }   
}

// program to check whether a number is palindrome or not