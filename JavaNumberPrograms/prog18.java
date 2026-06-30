import java.util.Scanner;
class prog18
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int n = 0;
        while(num>0)
        {
            int digit = num%10;
            n = n * 10 + digit;  // formula to reverse a number
            num /= 10;
        }
        System.out.println("Reverse of the number is : "+n);
    }   
}

// program to reverse a number