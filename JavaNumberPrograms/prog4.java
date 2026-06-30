import java.util.Scanner;
class prog4
{
    public static void m1(int a)
    {
        int lastDigit = a % 10;
        System.out.println("Last digit of the number is : "+lastDigit);
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        m1(num);
    }
}

// program to find the last digit or remainder of a number using one method ( m1 )